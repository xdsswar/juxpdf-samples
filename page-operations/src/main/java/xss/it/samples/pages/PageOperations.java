package xss.it.samples.pages;

import xss.it.pdf.PdfDocument;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Merging, splitting and reordering pages. Each result is saved to out/page-operations.
 */
public final class PageOperations {

    public static void main(String[] args) throws Exception {
        Path out = Files.createDirectories(Path.of("out", "page-operations"));
        Path report = Path.of("files/report.pdf");
        Path plan = Path.of("files/floor-plan.pdf");

        // Merge: the floor plan goes after the three report pages.
        PdfDocument merged = PdfDocument.load(report);
        merged.append(PdfDocument.load(plan));
        merged.save(out.resolve("merged.pdf"));
        System.out.println("merged.pdf          " + merged.pageCount() + " pages");

        // Import only some pages from another document.
        PdfDocument cover = PdfDocument.load(plan);
        cover.importPages(PdfDocument.load(report), 1, 0, 2);   // insert at index 1: report pages 1 and 3
        cover.save(out.resolve("selected.pdf"));
        System.out.println("selected.pdf        " + cover.pageCount() + " pages");

        // Split: one file per page.
        PdfDocument source = PdfDocument.load(report);
        for (int i = 0; i < source.pageCount(); i++) {
            source.extractPages(i).save(out.resolve("page-" + (i + 1) + ".pdf"));
        }
        System.out.println("page-N.pdf          " + source.pageCount() + " files");

        // Reorder: last page first, then remove the middle one.
        PdfDocument reordered = PdfDocument.load(report);
        reordered.movePage(2, 0);
        reordered.removePage(2);
        reordered.save(out.resolve("reordered.pdf"));
        System.out.println("reordered.pdf       " + reordered.pageCount() + " pages");

        // Reverse the whole document.
        PdfDocument reversed = PdfDocument.load(report);
        reversed.reversePages();
        reversed.save(out.resolve("reversed.pdf"));

        // Duplicate a page, e.g. to print two copies of a cover.
        PdfDocument copies = PdfDocument.load(report);
        copies.clonePage(0);
        copies.save(out.resolve("cover-twice.pdf"));
        System.out.println("cover-twice.pdf     " + copies.pageCount() + " pages");

        // Interleave two scans, fronts and backs, from a single-sided scanner.
        // true means the backs were scanned in reverse order, which is how a stack comes out.
        PdfDocument fronts = PdfDocument.load(report);
        fronts.interleave(PdfDocument.load(report), true);
        fronts.save(out.resolve("interleaved.pdf"));
        System.out.println("interleaved.pdf     " + fronts.pageCount() + " pages");
    }

    private PageOperations() {
    }
}
