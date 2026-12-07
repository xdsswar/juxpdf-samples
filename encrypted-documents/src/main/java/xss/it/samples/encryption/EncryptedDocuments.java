package xss.it.samples.encryption;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.document.PdfPermissions;
import xss.it.pdf.exceptions.PdfCertificateRequiredException;
import xss.it.pdf.exceptions.PdfPasswordException;

import java.nio.file.Path;

/**
 * Opening a password-protected PDF and reading what its owner allows.
 * files/protected.pdf uses AES-256. The user password is "reader".
 */
public final class EncryptedDocuments {

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "files/protected.pdf");
        String password = args.length > 1 ? args[1] : "reader";

        // Without a password the open fails, and the exception says what is needed.
        // Catch the certificate case first: it is a subclass of the password one.
        try {
            PdfDocument.load(file);
        } catch (PdfCertificateRequiredException e) {
            System.out.println("Needs a certificate and private key, not a password.");
        } catch (PdfPasswordException e) {
            System.out.println("No password given: " + e.getMessage());
        }

        try {
            PdfDocument.load(file, "wrong");
        } catch (PdfPasswordException e) {
            System.out.println("Wrong password: " + e.getMessage());
        }

        try (PdfDocument doc = PdfDocument.open(file, password)) {
            System.out.println();
            System.out.println("Opened " + file.getFileName());
            System.out.println("Cipher             : " + doc.encryption().map(Enum::name).orElse("none"));
            System.out.println("Owner password used: " + doc.openedWithOwnerPassword());

            // userPermissions() is what the file allows a reader who used the user password.
            // An application that respects them disables copy, print and so on.
            PdfPermissions p = doc.userPermissions();
            System.out.println("Print              : " + p.print());
            System.out.println("Copy text          : " + p.copyContent());
            System.out.println("Modify             : " + p.modifyContents());
            System.out.println("Fill forms         : " + p.fillForms());
            System.out.println("Assemble           : " + p.assembleDocument());
            System.out.println();
            System.out.println(doc.page(0).extractText());
        }
    }

    private EncryptedDocuments() {
    }
}
