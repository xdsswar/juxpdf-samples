package xss.it.samples.swing;

import xss.it.pdf.exceptions.PdfCancelledException;
import xss.it.pdf.geom.PdfRect;
import xss.it.pdf.render.PdfImage;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.render.PdfRenderOptions;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Draws one page. Rendering happens on a background thread so the window stays responsive,
 * and a render that is no longer wanted (the user zoomed again) is cancelled.
 */
final class PagePanel extends JPanel {

    // Zoom 1.0 shows the page at its real size on a 96 dpi screen. PDF units are 1/72 inch.
    private static final float SCREEN_DPI = 96f;
    private static final int MARGIN = 16;

    private final ExecutorService renderer = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "page-renderer");
        t.setDaemon(true);
        return t;
    });
    private final AtomicInteger generation = new AtomicInteger();

    private BufferedImage image;
    private float zoom = 1f;
    private float pageWidth;
    private float pageHeight;
    private List<PdfRect> highlights = List.of();

    PagePanel() {
        setBackground(new Color(0x52, 0x56, 0x59));
    }

    void show(PdfPage page, float zoom) {
        this.zoom = zoom;
        this.pageWidth = page.widthPoints();
        this.pageHeight = page.heightPoints();
        this.highlights = List.of();
        revalidate();
        repaint();

        // On a 150% display, render 1.5 times larger and let Graphics2D scale it back down,
        // otherwise the text looks blurred.
        double outputScale = getGraphicsConfiguration() != null
                ? getGraphicsConfiguration().getDefaultTransform().getScaleX()
                : 1.0;
        int width = (int) Math.round(viewWidth() * outputScale);
        int height = (int) Math.round(viewHeight() * outputScale);

        // Each new request bumps the generation. Older renders see the change and stop.
        int mine = generation.incrementAndGet();
        PdfRenderOptions options = PdfRenderOptions.defaults().cancelWhen(() -> generation.get() != mine);

        renderer.submit(() -> {
            try {
                BufferedImage rendered = toBufferedImage(page.render(width, height, options));
                SwingUtilities.invokeLater(() -> {
                    if (generation.get() == mine) {
                        image = rendered;
                        repaint();
                    }
                });
            } catch (PdfCancelledException ignored) {
                // A newer page or zoom level took over.
            }
        });
    }

    void highlight(List<PdfRect> rects) {
        highlights = rects;
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(Math.round(viewWidth()) + MARGIN * 2, Math.round(viewHeight()) + MARGIN * 2);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (pageWidth == 0) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        int x = Math.max(MARGIN, (getWidth() - Math.round(viewWidth())) / 2);
        int y = MARGIN;
        int w = Math.round(viewWidth());
        int h = Math.round(viewHeight());

        g2.setColor(Color.WHITE);
        g2.fillRect(x, y, w, h);
        if (image != null) {
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2.drawImage(image, x, y, w, h, null);
        }

        // Search hits come back in page points from the top-left, the same corner Swing uses,
        // so converting to the screen is one multiplication.
        float scale = viewWidth() / pageWidth;
        g2.setColor(new Color(255, 200, 0, 110));
        for (PdfRect r : highlights) {
            g2.fillRect(x + Math.round(r.x() * scale), y + Math.round(r.y() * scale),
                    Math.round(r.width() * scale), Math.round(r.height() * scale));
        }
        g2.dispose();
    }

    private float viewWidth() {
        return pageWidth * zoom * SCREEN_DPI / 72f;
    }

    private float viewHeight() {
        return pageHeight * zoom * SCREEN_DPI / 72f;
    }

    // jux-pdf renders to RGBA bytes. Swing wants packed ARGB ints.
    private static BufferedImage toBufferedImage(PdfImage source) {
        int width = source.width();
        int height = source.height();
        byte[] rgba = source.rgba();
        int[] argb = new int[width * height];
        for (int i = 0, p = 0; i < argb.length; i++, p += 4) {
            argb[i] = (rgba[p + 3] & 0xFF) << 24
                    | (rgba[p] & 0xFF) << 16
                    | (rgba[p + 1] & 0xFF) << 8
                    | (rgba[p + 2] & 0xFF);
        }
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        image.setRGB(0, 0, width, height, argb, 0, width);
        return image;
    }
}
