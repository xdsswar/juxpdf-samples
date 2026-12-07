package xss.it.samples.attachments;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.document.PdfAttachment;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Lists the files embedded in a PDF and saves them to out/attachments.
 */
public final class Attachments {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "attachments"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            if (doc.attachments().isEmpty()) {
                System.out.println("No attachments.");
                return;
            }

            for (PdfAttachment attachment : doc.attachments()) {
                System.out.printf("%s, %d bytes, \"%s\"%n", attachment.name(), attachment.size(), attachment.description());

                // An attachment that is damaged or uses an unsupported filter cannot be read.
                if (!attachment.readable()) {
                    System.out.println("  could not be read, skipped");
                    continue;
                }

                // The name comes from the file, so keep only the last part of it.
                Path target = out.resolve(Path.of(attachment.name()).getFileName().toString());
                Files.write(target, attachment.data());
                System.out.println("  saved " + target);
            }

            // PDF 2.0 documents can also tie files to the document with a stated purpose,
            // e.g. the XML of a Factur-X invoice.
            System.out.println("Associated files: " + doc.associatedFiles().size());
        }
    }

    private Attachments() {
    }
}
