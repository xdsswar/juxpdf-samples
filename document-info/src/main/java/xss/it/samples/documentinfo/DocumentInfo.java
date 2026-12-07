package xss.it.samples.documentinfo;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.document.PdfViewerPreferences;
import xss.it.pdf.render.PdfPage;

import java.nio.file.Path;

/**
 * Prints metadata, page sizes and page labels.
 */
public final class DocumentInfo {

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");

        // open() reads from disk as needed and keeps the file open until close().
        // load() reads the whole file into memory instead.
        try (PdfDocument doc = PdfDocument.open(file)) {
            System.out.println("Version   : " + doc.version());
            System.out.println("Pages     : " + doc.pageCount());
            System.out.println("Title     : " + doc.title());
            System.out.println("Author    : " + doc.author());
            System.out.println("Subject   : " + doc.subject());
            System.out.println("Keywords  : " + doc.keywords());
            System.out.println("Creator   : " + doc.creator());
            System.out.println("Producer  : " + doc.producer());
            System.out.println("Created   : " + doc.creationDate());
            System.out.println("Modified  : " + doc.modificationDate());
            System.out.println("Language  : " + doc.language());
            System.out.println("Encrypted : " + doc.encrypted());

            PdfViewerPreferences prefs = doc.viewerPreferences();
            System.out.println("Right to left : " + prefs.rightToLeft());
            System.out.println("Copies        : " + prefs.numCopies());
            System.out.println();

            for (int i = 0; i < doc.pageCount(); i++) {
                PdfPage page = doc.page(i);
                // The label is what a viewer shows as the page number, e.g. "iv" or "Q3-2".
                String label = doc.pageLabel(i).orElse(String.valueOf(i + 1));
                System.out.printf("Page %d  label=%s  %.0f x %.0f pt  rotation=%d%n",
                        i + 1, label, page.widthPoints(), page.heightPoints(), page.rotation());
            }
        }
    }

    private DocumentInfo() {
    }
}
