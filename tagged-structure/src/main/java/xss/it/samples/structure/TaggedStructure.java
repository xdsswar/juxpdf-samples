package xss.it.samples.structure;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.structure.PdfStructElement;

import java.nio.file.Path;
import java.util.List;

/**
 * Prints the structure tree of a tagged PDF: headings, paragraphs, tables and figures,
 * with their text and alternate descriptions. This is what a screen reader follows.
 */
public final class TaggedStructure {

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");

        try (PdfDocument doc = PdfDocument.open(file)) {
            for (int i = 0; i < doc.pageCount(); i++) {
                List<PdfStructElement> elements = doc.page(i).structure();
                System.out.println("Page " + (i + 1) + (elements.isEmpty() ? ": not tagged" : ""));
                for (PdfStructElement element : elements) {
                    print(element, 1);
                }
            }
        }
    }

    private static void print(PdfStructElement element, int depth) {
        String indent = "  ".repeat(depth);
        StringBuilder line = new StringBuilder(indent).append(element.type());
        if (element.text() != null && !element.text().isBlank()) {
            line.append("  \"").append(shorten(element.text())).append('"');
        }
        if (element.altText() != null && !element.altText().isBlank()) {
            line.append("  alt=\"").append(element.altText()).append('"');
        }
        System.out.println(line);
        for (PdfStructElement child : element.children()) {
            print(child, depth + 1);
        }
    }

    private static String shorten(String text) {
        String flat = text.replaceAll("\\s+", " ").trim();
        return flat.length() > 60 ? flat.substring(0, 57) + "..." : flat;
    }

    private TaggedStructure() {
    }
}
