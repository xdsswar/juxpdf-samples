package xss.it.samples.fonts;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.font.PdfDocumentFont;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

/**
 * Lists the fonts in a document and saves the embedded ones to out/fonts.
 */
public final class Fonts {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "fonts"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            for (PdfDocumentFont font : doc.fonts()) {
                System.out.printf("%-28s %-9s embedded=%-5s bold=%-5s italic=%s%n",
                        font.baseFont(), font.type(), font.embedded(), font.bold(), font.italic());

                // A font that is not embedded gets replaced when the page is drawn.
                if (font.resolution().substituted()) {
                    System.out.println("    drawn with " + font.resolution().substituteName());
                }

                Optional<byte[]> program = font.program();
                if (program.isPresent()) {
                    String name = font.baseFont().replaceAll("[^A-Za-z0-9._-]", "_");
                    Path target = out.resolve(name + "." + font.fileExtension());
                    Files.write(target, program.get());
                    System.out.println("    saved " + target);
                }
            }
        }
    }

    private Fonts() {
    }
}
