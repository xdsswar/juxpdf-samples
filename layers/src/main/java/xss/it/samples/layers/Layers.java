package xss.it.samples.layers;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.document.PdfLayer;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.render.PdfRenderOptions;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lists the layers (optional content groups) in a drawing and renders it with each layer turned off in turn.
 * <p>
 * The render options switch layers for one render only and leave the document as it was.
 */
public final class Layers {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/floor-plan.pdf");
        Path out = Files.createDirectories(Path.of("out", "layers"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            PdfPage page = doc.page(0);

            for (PdfLayer layer : doc.layers()) {
                System.out.println(layer.name() + (layer.visible() ? " (on)" : " (off)"));
            }

            page.renderAtScale(1.5f).write(out.resolve("all-layers.png"));

            for (PdfLayer layer : doc.layers()) {
                PdfRenderOptions options = PdfRenderOptions.defaults().layerVisible(layer, false);
                Path target = out.resolve("without-" + layer.name().toLowerCase() + ".png");
                page.render(Math.round(page.widthPoints() * 1.5f), Math.round(page.heightPoints() * 1.5f), options)
                        .write(target);
                System.out.println("wrote " + target);
            }
        }
    }

    private Layers() {
    }
}
