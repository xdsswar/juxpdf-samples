package xss.it.samples.standards;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.document.PdfArReport;
import xss.it.pdf.document.PdfUaReport;

import java.nio.file.Path;

/**
 * Checks a document against PDF/A-2 (archiving) and PDF/UA (accessibility).
 * Each finding names the clause of the standard it comes from.
 */
public final class StandardsCheck {

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");

        try (PdfDocument doc = PdfDocument.open(file)) {
            PdfArReport pdfa = doc.checkPdfA(PdfArReport.Part.A2);
            System.out.println("PDF/A-2 conforms: " + pdfa.conforms());
            // complete() is false when some rules could not be checked, so a pass is not claimed.
            System.out.println("Every rule checked: " + pdfa.complete());
            for (PdfArReport.Finding finding : pdfa.findings()) {
                System.out.println("  [" + finding.severity() + "] " + finding.clause() + ": " + finding.detail());
            }

            System.out.println();
            PdfUaReport ua = doc.checkAccessibility();
            System.out.println("PDF/UA violations: " + ua.violations().size() + ", advisories: " + ua.advisories().size());
            for (PdfUaReport.Finding finding : ua.findings()) {
                System.out.println("  [" + finding.severity() + "] " + finding.clause() + ": " + finding.detail());
            }
        }
    }

    private StandardsCheck() {
    }
}
