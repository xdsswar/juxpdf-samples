package xss.it.samples.javafx;

import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelFormat;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import xss.it.pdf.exceptions.PdfCancelledException;
import xss.it.pdf.geom.PdfRect;
import xss.it.pdf.render.PdfImage;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.render.PdfRenderOptions;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Shows one page. Rendering happens on a background thread so the window stays responsive,
 * and a render that is no longer wanted (the user zoomed again) is cancelled.
 */
final class PageView extends Pane {

    // Zoom 1.0 shows the page at its real size on a 96 dpi screen. PDF units are 1/72 inch.
    private static final double SCREEN_DPI = 96;

    private final ExecutorService renderer = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "page-renderer");
        t.setDaemon(true);
        return t;
    });
    private final AtomicInteger generation = new AtomicInteger();

    private final ImageView imageView = new ImageView();
    private final Pane highlightLayer = new Pane();
    private double scale = 1;

    PageView() {
        imageView.setSmooth(true);
        highlightLayer.setMouseTransparent(true);
        getChildren().addAll(imageView, highlightLayer);
        setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 2);");
    }

    void show(PdfPage page, double zoom, double outputScale) {
        scale = zoom * SCREEN_DPI / 72;
        double width = page.widthPoints() * scale;
        double height = page.heightPoints() * scale;
        setMinSize(width, height);
        setPrefSize(width, height);
        setMaxSize(width, height);
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        highlight(List.of());

        // On a 150% display, render 1.5 times larger so the text stays sharp.
        int pixelWidth = (int) Math.round(width * outputScale);
        int pixelHeight = (int) Math.round(height * outputScale);

        // Each new request bumps the generation. Older renders see the change and stop.
        int mine = generation.incrementAndGet();
        PdfRenderOptions options = PdfRenderOptions.defaults().cancelWhen(() -> generation.get() != mine);

        renderer.submit(() -> {
            try {
                WritableImage image = toFxImage(page.render(pixelWidth, pixelHeight, options));
                Platform.runLater(() -> {
                    if (generation.get() == mine) {
                        imageView.setImage(image);
                    }
                });
            } catch (PdfCancelledException ignored) {
                // A newer page or zoom level took over.
            }
        });
    }

    // Search hits come back in page points from the top-left, the same corner JavaFX uses.
    void highlight(List<PdfRect> rects) {
        highlightLayer.getChildren().clear();
        for (PdfRect r : rects) {
            Rectangle mark = new Rectangle(r.x() * scale, r.y() * scale, r.width() * scale, r.height() * scale);
            mark.setFill(Color.rgb(255, 200, 0, 0.45));
            highlightLayer.getChildren().add(mark);
        }
    }

    // jux-pdf renders to RGBA bytes. JavaFX takes BGRA, so swap red and blue.
    private static WritableImage toFxImage(PdfImage source) {
        int width = source.width();
        int height = source.height();
        byte[] bgra = source.rgba().clone();
        for (int p = 0; p < bgra.length; p += 4) {
            byte red = bgra[p];
            bgra[p] = bgra[p + 2];
            bgra[p + 2] = red;
        }
        WritableImage image = new WritableImage(width, height);
        image.getPixelWriter().setPixels(0, 0, width, height, PixelFormat.getByteBgraInstance(), bgra, 0, width * 4);
        return image;
    }
}
