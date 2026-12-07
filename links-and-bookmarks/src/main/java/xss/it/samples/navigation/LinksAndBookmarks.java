package xss.it.samples.navigation;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.action.PdfAction;
import xss.it.pdf.action.PdfDestination;
import xss.it.pdf.annotations.PdfLink;
import xss.it.pdf.outline.PdfBookmark;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Bookmarks, links, named destinations and the actions behind them.
 */
public final class LinksAndBookmarks {

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");

        try (PdfDocument doc = PdfDocument.open(file)) {
            System.out.println("Bookmarks");
            printBookmarks(doc.outline(), 1);

            System.out.println();
            System.out.println("Links");
            for (int p = 0; p < doc.pageCount(); p++) {
                for (PdfLink link : doc.page(p).links()) {
                    String target;
                    if (link.targetPageIndex() >= 0) {
                        target = "page " + (link.targetPageIndex() + 1);
                    } else if (link.uri() != null && !link.uri().isEmpty()) {
                        target = link.uri();
                    } else {
                        target = describe(link.action());
                    }
                    System.out.printf("  page %d, %.0f,%.0f %.0f x %.0f -> %s%n",
                            p + 1, link.x(), link.y(), link.width(), link.height(), target);
                }
            }

            Map<String, PdfDestination> named = doc.namedDestinations();
            System.out.println();
            System.out.println("Named destinations: " + (named.isEmpty() ? "none" : ""));
            named.forEach((name, dest) -> System.out.println("  " + name + " -> page " + (dest.pageIndex() + 1)));

            // What runs when the document opens, if anything.
            System.out.println("Open action: " + doc.openAction().map(LinksAndBookmarks::describe).orElse("none"));
        }
    }

    private static void printBookmarks(List<PdfBookmark> bookmarks, int depth) {
        for (PdfBookmark bookmark : bookmarks) {
            String where = bookmark.pageIndex() >= 0 ? "page " + (bookmark.pageIndex() + 1) : "no target";
            System.out.println("  ".repeat(depth) + bookmark.title() + "  (" + where + ")");
            printBookmarks(bookmark.children(), depth + 1);
        }
    }

    private static String describe(PdfAction action) {
        if (action instanceof PdfAction.GoTo goTo) {
            return "go to page " + (goTo.destination().pageIndex() + 1);
        } else if (action instanceof PdfAction.Uri uri) {
            return "open " + uri.uri();
        } else if (action instanceof PdfAction.JavaScript js) {
            return "run script " + js.script();
        } else if (action != null) {
            return action.type().toString();
        }
        return "nothing";
    }

    private LinksAndBookmarks() {
    }
}
