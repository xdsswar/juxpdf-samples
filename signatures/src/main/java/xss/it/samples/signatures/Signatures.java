package xss.it.samples.signatures;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.form.PdfSignature;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.cert.X509Certificate;

/**
 * Verifies the digital signatures in a PDF, then changes one byte of the signed file
 * to show what a tampered document reports.
 * <p>
 * The check covers integrity (the bytes are the ones that were signed) and coverage
 * (how much of the file the signature includes). Whether to trust the signer is up to you:
 * the certificates are handed back for your own trust store to judge.
 */
public final class Signatures {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/signed.pdf");
        byte[] bytes = Files.readAllBytes(file);

        System.out.println("== " + file.getFileName() + " ==");
        verify(bytes);

        // Change one letter of the title, "Service Agreement" to "Service Agreemant".
        // The file is still a valid PDF of the same length, but no longer what was signed.
        String text = new String(bytes, StandardCharsets.ISO_8859_1);
        int at = text.indexOf("Agreement");
        if (at >= 0) {
            byte[] tampered = bytes.clone();
            tampered[at + 6] = 'a';
            System.out.println();
            System.out.println("== same file, one byte changed ==");
            verify(tampered);
        }
    }

    private static void verify(byte[] bytes) {
        PdfDocument doc = PdfDocument.load(bytes);
        if (doc.signatures().isEmpty()) {
            System.out.println("Not signed.");
            return;
        }
        for (PdfSignature signature : doc.signatures()) {
            PdfSignature.Check check = signature.check();
            System.out.println("Field    : " + signature.fieldName());
            System.out.println("Signer   : " + signature.signerName());
            System.out.println("Reason   : " + signature.reason());
            System.out.println("Location : " + signature.location());
            // "Claimed" because the signer wrote this time, the signature does not prove it.
            System.out.println("Time     : " + signature.claimedSigningTime());
            System.out.println("Status   : " + check.status());
            System.out.println("Detail   : " + check.detail());
            for (X509Certificate cert : signature.certificates()) {
                System.out.println("Cert     : " + cert.getSubjectX500Principal().getName()
                        + ", valid until " + cert.getNotAfter());
            }
        }
    }

    private Signatures() {
    }
}
