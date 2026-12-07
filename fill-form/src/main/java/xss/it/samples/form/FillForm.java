package xss.it.samples.form;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.form.PdfForm;
import xss.it.pdf.form.PdfFormField;
import xss.it.pdf.form.PdfFormWidget;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * Reads the fields of a form, fills them in and saves the result.
 * Setting a value also redraws the field, so the saved file looks filled in any viewer.
 */
public final class FillForm {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/application-form.pdf");
        Path out = Files.createDirectories(Path.of("out", "fill-form"));

        PdfDocument doc = PdfDocument.load(file);
        PdfForm form = doc.form();

        System.out.println("Fields before filling:");
        Map<String, PdfFormField> byName = new HashMap<>();
        for (PdfFormField field : form.fields()) {
            byName.put(field.name(), field);
            System.out.printf("  %-18s %-12s value=%-10s required=%-5s options=%s%n",
                    field.name(), field.type(), field.value(), field.required(), field.options());
        }
        System.out.println("Complete: " + form.isComplete());

        byName.get("applicant.name").setValue("Maria Gonzalez");
        byName.get("applicant.company").setValue("Lakeside Dental Clinic");
        byName.get("applicant.email").setValue("maria@example.com");
        byName.get("applicant.phone").setValue("+1 416 555 0182");
        byName.get("plan").selectOption(2);            // Priority
        byName.get("terms").setChecked(true);

        // A radio group is one field with a widget per option. Checking a widget
        // unchecks the others. The second "contact" widget is Phone.
        doc.page(0).formWidgets().stream()
                .filter(w -> w.field().name().equals("contact"))
                .skip(1)
                .findFirst()
                .ifPresent(w -> w.setChecked(true));
        byName.get("notes").setValue("Two chairs in room 3 need a service visit before the 15th.\n"
                + "Parking is at the back of the building.");

        System.out.println();
        System.out.println("Fields after filling:");
        for (PdfFormField field : form.fields()) {
            System.out.printf("  %-18s %s%n", field.name(), field.value().replace("\n", " / "));
        }
        System.out.println("Complete: " + form.isComplete());

        // Where each field sits on the page, in points from the top-left corner.
        System.out.println();
        for (PdfFormWidget widget : doc.page(0).formWidgets()) {
            System.out.printf("  %-18s %.0f,%.0f %.0f x %.0f%n",
                    widget.field().name(), widget.x(), widget.y(), widget.width(), widget.height());
        }

        doc.save(out.resolve("filled.pdf"));
        doc.page(0).renderAtScale(1.5f).write(out.resolve("filled.png"));

        // The values alone, as FDF, can be imported into a blank copy of the same form.
        byte[] fdf = form.exportData();
        Files.write(out.resolve("values.fdf"), fdf);

        PdfDocument blank = PdfDocument.load(file);
        int imported = blank.form().importData(fdf);
        System.out.println();
        System.out.println("Imported " + imported + " values into a blank copy");

        System.out.println("Saved to " + out.toAbsolutePath());
    }

    private FillForm() {
    }
}
