package xss.it.samples.extract;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.text.PdfLayoutOptions;
import xss.it.pdf.text.PdfTextStripper;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * The different ways to get text out of a PDF.
 */
public final class ExtractText {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "extract-text"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            PdfPage page = doc.page(0);

            // Reading order. Good for search indexes and for feeding text to other tools.
            System.out.println("== extractText ==");
            System.out.println(page.extractText());

            // Layout preserved: columns stay side by side, so a table still reads as a table.
            // PdfTextStripper.text(doc) does the whole document, with pages separated by a form feed.
            String laidOut = PdfTextStripper.text(doc.page(1));
            Files.writeString(out.resolve("page-2-layout.txt"), laidOut);

            // INK trims the page margins, so the text starts at column zero.
            System.out.println("== layout, margins trimmed ==");
            System.out.println(PdfTextStripper.text(doc.page(1), PdfLayoutOptions.defaults().origin(PdfLayoutOptions.Origin.INK)));

            // Just the text inside a rectangle, in points from the top-left.
            System.out.println("== textInRect ==");
            System.out.println(page.textInRect(50, 50, 500, 60));
            System.out.println();

            // Tagged documents record their reading order, which is better than guessing
            // from positions. Untagged pages fall back to extractText().
            System.out.println("== extractTextStructured ==");
            System.out.println(page.extractTextStructured());

            // Headings, paragraphs and tables as Markdown.
            Files.writeString(out.resolve("report.md"), doc.toMarkdown());
        }

        System.out.println("page-2-layout.txt and report.md written to " + out.toAbsolutePath());
    }

    private ExtractText() {
    }
}
