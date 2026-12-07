package xss.it.samples.content;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.content.PdfContentObject;
import xss.it.pdf.content.PdfFormObject;
import xss.it.pdf.content.PdfImageObject;
import xss.it.pdf.content.PdfPathObject;
import xss.it.pdf.content.PdfTextBlock;
import xss.it.pdf.content.PdfTextObject;
import xss.it.pdf.render.PdfPage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Walks the objects a page draws: text, paths, images, shadings and nested forms.
 * Images are decoded and saved to out/content-objects.
 */
public final class ContentObjects {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "content-objects"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            for (int p = 0; p < doc.pageCount(); p++) {
                PdfPage page = doc.page(p);
                List<PdfContentObject> objects = page.objects();

                Map<PdfContentObject.Kind, Integer> counts = new EnumMap<>(PdfContentObject.Kind.class);
                for (PdfContentObject object : objects) {
                    counts.merge(object.kind(), 1, Integer::sum);
                }
                System.out.println("Page " + (p + 1) + ": " + counts);

                // The first few objects in drawing order.
                for (PdfContentObject object : objects.subList(0, Math.min(5, objects.size()))) {
                    System.out.println("  " + describe(object));
                }

                for (PdfImageObject image : page.images()) {
                    if (image.decodable()) {
                        Path target = out.resolve("page-" + (p + 1) + "-image-" + image.index() + ".png");
                        image.decode().write(target);
                        System.out.printf("  image %d x %d px saved to %s%n", image.pixelWidth(), image.pixelHeight(), target);
                    }
                }

                // Text grouped into paragraphs, the way a word processor would see it.
                for (PdfTextBlock block : page.textBlocks()) {
                    System.out.println("  block, " + block.lines().size() + " line(s): " + shorten(block.text()));
                }
                System.out.println();
            }
        }
    }

    private static String describe(PdfContentObject object) {
        return switch (object.kind()) {
            case TEXT -> {
                PdfTextObject text = (PdfTextObject) object;
                yield String.format("text  \"%s\" %s %.0fpt %s",
                        shorten(text.text()), text.fontName(), text.fontSize(), text.color().toHex());
            }
            case PATH -> {
                PdfPathObject path = (PdfPathObject) object;
                yield String.format("path  filled=%s stroked=%s at %s", path.filled(), path.stroked(), path.bounds());
            }
            case IMAGE -> "image at " + object.bounds();
            case FORM -> "form with " + ((PdfFormObject) object).objects().size() + " nested objects";
            case SHADING -> "shading at " + object.bounds();
        };
    }

    private static String shorten(String text) {
        String flat = text.replaceAll("\\s+", " ").trim();
        return flat.length() > 40 ? flat.substring(0, 37) + "..." : flat;
    }

    private ContentObjects() {
    }
}
