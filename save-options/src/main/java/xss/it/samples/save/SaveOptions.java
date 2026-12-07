package xss.it.samples.save;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.document.PdfSaveOptions;

import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

/**
 * The ways a document can be written, and what each one is for.
 */
public final class SaveOptions {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "save-options"));

        PdfDocument doc = PdfDocument.load(file);
        System.out.printf("%-22s %7d bytes%n", "original", Files.size(file));

        // Classic layout: objects, then a cross-reference table.
        doc.save(out.resolve("classic.pdf"));
        report("save", out.resolve("classic.pdf"));

        // Object streams and a compressed cross-reference. The smallest output.
        doc.saveCompact(out.resolve("compact.pdf"));
        report("saveCompact", out.resolve("compact.pdf"));

        // "Fast web view": page one can be shown before the rest has downloaded.
        doc.saveLinearized(out.resolve("linearized.pdf"));
        report("saveLinearized", out.resolve("linearized.pdf"));

        // Pick the trade-offs yourself. Level 1 is fast, level 9 is small.
        doc.save(out.resolve("fast.pdf"), PdfSaveOptions.defaults().compressionLevel(1).objectStreams(false));
        report("compressionLevel(1)", out.resolve("fast.pdf"));

        // Any OutputStream works too, e.g. a servlet response.
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        doc.save(buffer);
        System.out.printf("%-22s %7d bytes%n", "to an OutputStream", buffer.size());

        incremental(Path.of("files/signed.pdf"), out);
    }

    /*
     * An incremental save keeps the original bytes exactly as they were and appends the changes.
     * That is what keeps a signature valid: a full save rewrites the file, and the signed bytes
     * are gone. Load a fresh copy for it, because the saves above have already rewritten "doc".
     */
    private static void incremental(Path signedFile, Path out) throws Exception {
        byte[] original = Files.readAllBytes(signedFile);

        PdfDocument signed = PdfDocument.load(original);
        byte[] incremental = signed.saveIncremental();
        byte[] full = signed.save();
        Files.write(out.resolve("signed-incremental.pdf"), incremental);
        Files.write(out.resolve("signed-full.pdf"), full);

        boolean untouched = Arrays.equals(original, 0, original.length, incremental, 0, original.length);
        System.out.println();
        System.out.println("saveIncremental on " + signedFile.getFileName());
        System.out.println("  original bytes untouched : " + untouched);
        System.out.println("  bytes appended           : " + (incremental.length - original.length));
        System.out.println("  signature after it       : " + PdfDocument.load(incremental).signatures().get(0).check().status());
        System.out.println("  signature after save()   : " + PdfDocument.load(full).signatures().get(0).check().status());
    }

    private static void report(String label, Path file) throws Exception {
        System.out.printf("%-22s %7d bytes%n", label, Files.size(file));
    }

    private SaveOptions() {
    }
}
