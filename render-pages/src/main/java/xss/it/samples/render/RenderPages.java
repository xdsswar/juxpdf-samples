package xss.it.samples.render;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.geom.PdfRect;
import xss.it.pdf.render.PdfImage;
import xss.it.pdf.render.PdfImageFormat;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.render.PdfRenderOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Renders pages to image files in out/render-pages.
 * No AWT is involved: a render is plain RGBA bytes, and jux-pdf encodes them itself.
 */
public final class RenderPages {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "render-pages"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            PdfPage page = doc.page(0);

            // 150 dpi. Page sizes are in points, 72 per inch.
            float dpi = 150;
            int width = Math.round(page.widthPoints() * dpi / 72);
            int height = Math.round(page.heightPoints() * dpi / 72);
            page.render(width, height).write(out.resolve("page-1.png"));

            // The same thing by scale factor. 2.0 is 144 dpi.
            page.renderAtScale(2.0f).write(out.resolve("page-1-x2.jpg"));

            // Options: grayscale, and leave annotations (the highlight and the note) out.
            PdfRenderOptions plain = PdfRenderOptions.defaults()
                    .grayscale(true)
                    .renderAnnotations(false);
            page.render(width, height, plain).write(out.resolve("page-1-gray.png"));

            // A region of the page, in points from the top-left corner, rendered at 4x.
            PdfRect region = new PdfRect(40, 40, 300, 120);
            page.render(1200, 480, region, 0, PdfRenderOptions.defaults()).write(out.resolve("page-1-header.png"));

            // Encode to bytes instead of a file, e.g. to send over HTTP.
            byte[] webp = page.renderAtScale(1.0f).encode(PdfImageFormat.WEBP);
            Files.write(out.resolve("page-1.webp"), webp);

            // Raw pixels, if you need to hand them to something else.
            PdfImage small = page.renderAtScale(0.25f);
            byte[] rgba = small.rgba();
            System.out.printf("Thumbnail is %d x %d, %d bytes of RGBA%n", small.width(), small.height(), rgba.length);

            // Every page into one multi-page TIFF.
            List<PdfImage> all = new ArrayList<>();
            for (int i = 0; i < doc.pageCount(); i++) {
                all.add(doc.page(i).renderAtScale(1.0f));
            }
            Files.write(out.resolve("all-pages.tiff"), PdfImage.encodeTiff(all));
        }

        System.out.println("Images written to " + out.toAbsolutePath());
    }

    private RenderPages() {
    }
}
