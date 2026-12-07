package xss.it.samples.scripts;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.action.PdfAction;
import xss.it.pdf.action.PdfActionTrigger;
import xss.it.pdf.exceptions.PdfValueRejectedException;
import xss.it.pdf.form.PdfFormField;
import xss.it.pdf.script.PdfScriptHost;
import xss.it.pdf.script.PdfScriptOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/**
 * Runs the JavaScript inside a PDF form, the way a viewer would.
 * <p>
 * The order form has three scripts: quantity is validated to 1..100, the total is calculated
 * from quantity, price and discount, and price and total are formatted as money.
 * Scripts run in a sandbox with no file, network or Java access.
 */
public final class FormScripts {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/order-form.pdf");
        Path out = Files.createDirectories(Path.of("out", "form-scripts"));

        PdfDocument doc = PdfDocument.load(file);

        // The scripts can be read without running anything.
        for (PdfFormField field : doc.form().fields()) {
            for (Map.Entry<PdfActionTrigger, PdfAction> entry : field.additionalActions().entrySet()) {
                if (entry.getValue() instanceof PdfAction.JavaScript js) {
                    System.out.println(field.name() + " on " + entry.getKey() + ": " + js.script());
                }
            }
        }
        System.out.println();

        // Anything a script asks of the outside world goes through the host.
        // Here an alert is printed instead of shown in a dialog.
        PdfScriptHost host = new PdfScriptHost() {
            @Override
            public AlertResult alert(String message, String title, AlertButtons buttons, AlertIcon icon) {
                System.out.println("Script alert: " + message);
                return AlertResult.OK;
            }
        };
        doc.enableScripting(PdfScriptOptions.defaults().host(host));
        doc.runOpenActions();

        PdfFormField qty = field(doc, "qty");
        PdfFormField price = field(doc, "price");
        PdfFormField discount = field(doc, "discount");
        PdfFormField total = field(doc, "total");

        // Each change runs validation, then every calculation, then formatting.
        // The value stays a plain number; only what the field shows is formatted.
        price.setValue("12.5");
        System.out.println("price=12.5            value = " + price.value());

        qty.setValue("8");
        System.out.println("qty=8                 total = " + total.value());

        discount.setValue("15");
        System.out.println("qty=8, discount=15    total = " + total.value());

        // The validate script refuses a quantity over 100, and the old value stays.
        try {
            qty.setValue("250");
        } catch (PdfValueRejectedException e) {
            System.out.println("qty=250 rejected for field '" + e.fieldName() + "', qty is still " + qty.value());
        }

        doc.save(out.resolve("order-filled.pdf"));
        doc.page(0).renderAtScale(1.5f).write(out.resolve("order-filled.png"));
        System.out.println("Saved to " + out.toAbsolutePath());
    }

    private static PdfFormField field(PdfDocument doc, String name) {
        return doc.form().fields().stream()
                .filter(f -> f.name().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("no field named " + name));
    }

    private FormScripts() {
    }
}
