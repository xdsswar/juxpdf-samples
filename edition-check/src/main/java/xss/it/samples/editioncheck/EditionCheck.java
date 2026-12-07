package xss.it.samples.editioncheck;

import xss.it.pdf.JuxPdf;
import xss.it.pdf.PdfDocument;
import xss.it.pdf.exceptions.PdfLicenseException;
import xss.it.pdf.geom.PageSize;

/**
 * Tells which jux-pdf jar is running. The free jar has the same API as the licensed one,
 * but its editing methods throw {@link PdfLicenseException}.
 */
public final class EditionCheck {

    public static void main(String[] args) {
        System.out.println("Version  : " + JuxPdf.VERSION);
        System.out.println("Producer : " + JuxPdf.PRODUCER);
        System.out.println("Licensed : " + JuxPdf.licensed());

        try {
            new PdfDocument().addPage(PageSize.A4);
            System.out.println("addPage worked, this is the licensed jar.");
        } catch (PdfLicenseException e) {
            System.out.println("addPage refused: " + e.getMessage());
        }
    }

    private EditionCheck() {
    }
}
