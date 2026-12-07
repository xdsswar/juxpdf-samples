package xss.it.samples.tables;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.text.PdfExtractedCell;
import xss.it.pdf.text.PdfExtractedTable;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Finds tables on each page and writes them out as CSV and JSON.
 * Ruled tables are found from their lines, borderless ones from how the text lines up.
 */
public final class ExtractTables {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "extract-tables"));

        try (PdfDocument doc = PdfDocument.open(file)) {
            for (int p = 0; p < doc.pageCount(); p++) {
                List<PdfExtractedTable> tables = doc.page(p).tables();
                for (int t = 0; t < tables.size(); t++) {
                    PdfExtractedTable table = tables.get(t);
                    System.out.printf("Page %d, table %d: %d x %d, %s, at %s%n",
                            p + 1, t + 1, table.rowCount(), table.columnCount(), table.kind(), table.bounds());

                    for (List<String> row : table.rows()) {
                        System.out.println("  " + String.join(" | ", row));
                    }

                    // Cells know their span and position, for when rows() is not enough.
                    PdfExtractedCell corner = table.cell(0, 0);
                    System.out.println("  first cell: '" + corner.text() + "' spans " + corner.columnSpan() + " column(s)");

                    String name = "page-" + (p + 1) + "-table-" + (t + 1);
                    Files.writeString(out.resolve(name + ".csv"), table.toCsv());
                    Files.writeString(out.resolve(name + ".json"), table.toJson());
                }
            }
        }

        System.out.println("CSV and JSON written to " + out.toAbsolutePath());
    }

    private ExtractTables() {
    }
}
