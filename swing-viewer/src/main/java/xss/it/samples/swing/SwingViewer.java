package xss.it.samples.swing;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.exceptions.PdfException;
import xss.it.pdf.exceptions.PdfPasswordException;
import xss.it.pdf.geom.PdfRect;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.text.PdfTextMatch;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * A small PDF viewer in Swing: open a file, move between pages, zoom and search.
 * The page itself is drawn by {@link PagePanel}.
 */
public final class SwingViewer extends JFrame {

    private static final float[] ZOOMS = {0.5f, 0.75f, 1f, 1.25f, 1.5f, 2f, 3f, 4f};

    private final PagePanel pagePanel = new PagePanel();
    private final JLabel pageLabel = new JLabel();
    private final JLabel zoomLabel = new JLabel();
    private final JTextField searchField = new JTextField(14);

    private PdfDocument doc;
    private int pageIndex;
    private int zoomIndex = 2;

    public SwingViewer() {
        super("jux-pdf Swing viewer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JToolBar bar = new JToolBar();
        bar.setFloatable(false);
        bar.add(button("Open", this::chooseFile));
        bar.addSeparator();
        bar.add(button("<", () -> showPage(pageIndex - 1)));
        bar.add(pageLabel);
        bar.add(button(">", () -> showPage(pageIndex + 1)));
        bar.addSeparator();
        bar.add(button("-", () -> zoom(-1)));
        bar.add(zoomLabel);
        bar.add(button("+", () -> zoom(1)));
        bar.addSeparator();
        bar.add(new JLabel("Find "));
        bar.add(searchField);
        searchField.addActionListener(e -> search(searchField.getText()));
        searchField.setMaximumSize(searchField.getPreferredSize());

        JScrollPane scroll = new JScrollPane(pagePanel);
        scroll.getVerticalScrollBar().setUnitIncrement(24);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        add(bar, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        setSize(new Dimension(900, 1000));
        setLocationRelativeTo(null);
        updateLabels();
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser(Path.of("files").toFile());
        chooser.setFileFilter(new FileNameExtensionFilter("PDF files", "pdf"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            open(chooser.getSelectedFile().toPath());
        }
    }

    void open(Path file) {
        PdfDocument opened;
        try {
            opened = PdfDocument.open(file);
        } catch (PdfPasswordException e) {
            String password = JOptionPane.showInputDialog(this, "Password for " + file.getFileName());
            if (password == null) {
                return;
            }
            try {
                opened = PdfDocument.open(file, password);
            } catch (PdfException again) {
                JOptionPane.showMessageDialog(this, again.getMessage(), "Cannot open", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (PdfException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Cannot open", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // open() keeps the file handle, so the old document is closed once the new one is ready.
        if (doc != null) {
            doc.close();
        }
        doc = opened;
        setTitle(file.getFileName() + " - jux-pdf Swing viewer");
        showPage(0);
    }

    private void showPage(int index) {
        if (doc == null || index < 0 || index >= doc.pageCount()) {
            return;
        }
        pageIndex = index;
        pagePanel.show(doc.page(index), ZOOMS[zoomIndex]);
        updateLabels();
    }

    private void zoom(int step) {
        zoomIndex = Math.max(0, Math.min(ZOOMS.length - 1, zoomIndex + step));
        showPage(pageIndex);
    }

    // Finds the text on the current page or the next one that has it, and highlights every match there.
    private void search(String text) {
        if (doc == null || text.isBlank()) {
            pagePanel.highlight(List.of());
            return;
        }
        for (int n = 0; n < doc.pageCount(); n++) {
            int index = (pageIndex + n) % doc.pageCount();
            PdfPage page = doc.page(index);
            List<PdfTextMatch> matches = page.findText(text, false, false);
            if (!matches.isEmpty()) {
                List<PdfRect> rects = new ArrayList<>();
                for (PdfTextMatch match : matches) {
                    rects.addAll(page.charRects(match.startChar(), match.charCount()));
                }
                showPage(index);
                pagePanel.highlight(rects);
                return;
            }
        }
        pagePanel.highlight(List.of());
        JOptionPane.showMessageDialog(this, "\"" + text + "\" was not found.");
    }

    private void updateLabels() {
        if (doc == null) {
            pageLabel.setText("  -  ");
        } else {
            // Show the page label too when the document has its own numbering.
            String label = doc.pageLabel(pageIndex).orElse(null);
            pageLabel.setText("  " + (pageIndex + 1) + " / " + doc.pageCount() + (label != null ? " (" + label + ")" : "") + "  ");
        }
        zoomLabel.setText("  " + Math.round(ZOOMS[zoomIndex] * 100) + "%  ");
    }

    private static JButton button(String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // The default look and feel is fine too.
            }
            SwingViewer viewer = new SwingViewer();
            viewer.setVisible(true);
            Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
            if (Files.exists(file)) {
                viewer.open(file);
            }
        });
    }
}
