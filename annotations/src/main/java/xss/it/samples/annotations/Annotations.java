package xss.it.samples.annotations;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.annotations.PdfAnnotation;
import xss.it.pdf.annotations.PdfAnnotationFormat;
import xss.it.pdf.annotations.PdfHighlightAnnotation;
import xss.it.pdf.annotations.PdfLinkAnnotation;
import xss.it.pdf.annotations.PdfMarkupAnnotation;
import xss.it.pdf.annotations.PdfTextNoteAnnotation;
import xss.it.pdf.geom.PdfRect;
import xss.it.pdf.render.PdfPage;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Reads the comments, highlights, notes and other annotations in a document,
 * and exports them as XFDF so another viewer can import them.
 */
public final class Annotations {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "annotations"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            for (int p = 0; p < doc.pageCount(); p++) {
                PdfPage page = doc.page(p);
                for (PdfAnnotation annotation : page.annotations()) {
                    System.out.printf("Page %d  %-10s at %.0f,%.0f  %.0f x %.0f%n", p + 1, annotation.subtype(),
                            annotation.x(), annotation.y(), annotation.width(), annotation.height());

                    // Markup annotations are the ones people write: they have an author and a date.
                    if (annotation instanceof PdfMarkupAnnotation markup) {
                        System.out.println("    by " + markup.author() + ": " + markup.contents());
                        for (PdfMarkupAnnotation reply : markup.replies()) {
                            System.out.println("    reply from " + reply.author() + ": " + reply.contents());
                        }
                    }

                    if (annotation instanceof PdfHighlightAnnotation highlight) {
                        // The highlighted words, read back from under the highlight.
                        PdfRect quad = highlight.quadPoints().get(0);
                        System.out.println("    highlights \"" + page.textInRect(quad.x(), quad.y(), quad.width(), quad.height()).trim() + "\"");
                    } else if (annotation instanceof PdfTextNoteAnnotation note) {
                        System.out.println("    icon " + note.iconName() + ", open " + note.open());
                    } else if (annotation instanceof PdfLinkAnnotation link) {
                        System.out.println("    goes to " + (link.targetPageIndex() >= 0 ? "page " + (link.targetPageIndex() + 1) : link.uri()));
                    }
                }
            }

            // Hit testing, for a viewer that shows a tooltip when the mouse is over a note.
            PdfPage first = doc.page(0);
            PdfAnnotation note = first.annotations().stream()
                    .filter(a -> a instanceof PdfTextNoteAnnotation)
                    .findFirst()
                    .orElseThrow();
            first.annotationAt(note.x() + 5, note.y() + 5)
                    .ifPresent(a -> System.out.println("\nUnder the mouse: " + a.subtype() + ", \"" + a.contents() + "\""));

            Files.write(out.resolve("comments.xfdf"), doc.exportAnnotations(PdfAnnotationFormat.XFDF));
            System.out.println("Exported to " + out.resolve("comments.xfdf"));
        }
    }

    private Annotations() {
    }
}
