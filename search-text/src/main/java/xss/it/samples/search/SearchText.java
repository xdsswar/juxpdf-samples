package xss.it.samples.search;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.geom.PdfRect;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.text.PdfStyledChar;
import xss.it.pdf.text.PdfTextChar;
import xss.it.pdf.text.PdfTextLink;
import xss.it.pdf.text.PdfTextMatch;

import java.nio.file.Path;
import java.util.List;

/**
 * Searching, character positions, hit testing and links found in the text.
 * Everything a viewer needs for find, select and copy.
 */
public final class SearchText {

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        String query = args.length > 1 ? args[1] : "visits";

        try (PdfDocument doc = PdfDocument.open(file)) {
            // Search every page. Matches are character ranges; charRects turns a range
            // into rectangles you can highlight. Several when the match wraps a line.
            for (int i = 0; i < doc.pageCount(); i++) {
                PdfPage page = doc.page(i);
                // matchCase = false, wholeWord = true
                for (PdfTextMatch match : page.findText(query, false, true)) {
                    List<PdfRect> rects = page.charRects(match.startChar(), match.charCount());
                    System.out.printf("page %d, chars %d-%d, at %s%n",
                            i + 1, match.startChar(), match.startChar() + match.charCount() - 1, rects.get(0));
                }
            }

            PdfPage page = doc.page(0);

            // One entry per character, with its box in points.
            List<PdfTextChar> chars = page.chars();
            PdfTextChar first = chars.get(0);
            System.out.printf("%n%d characters on page 1, the first is '%s' at %.1f, %.1f%n",
                    chars.size(), Character.toString(first.unicode()), first.x(), first.y());

            // The same characters with font, size and colour.
            PdfStyledChar styled = page.styledChars().get(0);
            System.out.println("It is set in " + styled.style().fontName() + " at " + styled.style().fontSize() + " pt");

            // Which character is under the mouse? -1 means none.
            int index = page.charIndexAt(first.x() + first.width() / 2, first.y() + first.height() / 2);
            System.out.println("Character under the point: " + index);

            // URLs and email addresses typed in the text, even where no link annotation exists.
            System.out.println();
            for (PdfTextLink link : page.textLinks()) {
                System.out.println("link in text: " + link.url() + " at " + link.rects().get(0));
            }
        }
    }

    private SearchText() {
    }
}
