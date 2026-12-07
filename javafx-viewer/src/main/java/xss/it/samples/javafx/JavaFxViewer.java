package xss.it.samples.javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import xss.it.pdf.PdfDocument;
import xss.it.pdf.exceptions.PdfException;
import xss.it.pdf.exceptions.PdfPasswordException;
import xss.it.pdf.geom.PdfRect;
import xss.it.pdf.render.PdfPage;
import xss.it.pdf.text.PdfTextMatch;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * A small PDF viewer in JavaFX: open a file, move between pages, zoom and search.
 * No SwingNode and no WebView; jux-pdf renders to bytes and {@link PageView} puts them in an ImageView.
 */
public final class JavaFxViewer extends Application {

    private static final double[] ZOOMS = {0.5, 0.75, 1, 1.25, 1.5, 2, 3, 4};

    private final PageView pageView = new PageView();
    private final Label pageLabel = new Label("-");
    private final Label zoomLabel = new Label();
    private final TextField searchField = new TextField();

    private Stage stage;
    private PdfDocument doc;
    private int pageIndex;
    private int zoomIndex = 2;

    @Override
    public void start(Stage stage) {
        this.stage = stage;

        searchField.setPromptText("Find");
        searchField.setPrefColumnCount(14);
        searchField.setOnAction(e -> search(searchField.getText()));

        ToolBar bar = new ToolBar(
                button("Open", this::chooseFile),
                new Separator(),
                button("<", () -> showPage(pageIndex - 1)), pageLabel, button(">", () -> showPage(pageIndex + 1)),
                new Separator(),
                button("-", () -> zoom(-1)), zoomLabel, button("+", () -> zoom(1)),
                new Separator(),
                searchField);

        StackPane centered = new StackPane(pageView);
        centered.setAlignment(Pos.TOP_CENTER);
        centered.setPadding(new Insets(16));
        centered.setStyle("-fx-background-color: #525659;");

        ScrollPane scroll = new ScrollPane(centered);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #525659;");

        BorderPane root = new BorderPane(scroll);
        root.setTop(bar);

        stage.setTitle("jux-pdf JavaFX viewer");
        stage.setScene(new Scene(root, 900, 1000));
        stage.setOnHidden(e -> {
            if (doc != null) {
                doc.close();
            }
        });
        stage.show();
        updateLabels();

        List<String> args = getParameters().getRaw();
        Path file = Path.of(args.isEmpty() ? "files/report.pdf" : args.get(0));
        if (Files.exists(file)) {
            open(file);
        }
    }

    private void chooseFile() {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF files", "*.pdf"));
        File files = new File("files");
        if (files.isDirectory()) {
            chooser.setInitialDirectory(files);
        }
        File chosen = chooser.showOpenDialog(stage);
        if (chosen != null) {
            open(chosen.toPath());
        }
    }

    private void open(Path file) {
        PdfDocument opened;
        try {
            opened = PdfDocument.open(file);
        } catch (PdfPasswordException e) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setHeaderText("Password for " + file.getFileName());
            Optional<String> password = dialog.showAndWait();
            if (password.isEmpty()) {
                return;
            }
            try {
                opened = PdfDocument.open(file, password.get());
            } catch (PdfException again) {
                error(again.getMessage());
                return;
            }
        } catch (PdfException e) {
            error(e.getMessage());
            return;
        }

        if (doc != null) {
            doc.close();
        }
        doc = opened;
        stage.setTitle(file.getFileName() + " - jux-pdf JavaFX viewer");
        showPage(0);
    }

    private void showPage(int index) {
        if (doc == null || index < 0 || index >= doc.pageCount()) {
            return;
        }
        pageIndex = index;
        pageView.show(doc.page(index), ZOOMS[zoomIndex], stage.getOutputScaleX());
        updateLabels();
    }

    private void zoom(int step) {
        zoomIndex = Math.max(0, Math.min(ZOOMS.length - 1, zoomIndex + step));
        showPage(pageIndex);
    }

    // Finds the text on the current page or the next one that has it, and highlights every match there.
    private void search(String text) {
        if (doc == null || text.isBlank()) {
            pageView.highlight(List.of());
            return;
        }
        for (int n = 0; n < doc.pageCount(); n++) {
            int index = (pageIndex + n) % doc.pageCount();
            PdfPage page = doc.page(index);
            List<PdfTextMatch> matches = page.findText(text, false, false);
            if (!matches.isEmpty()) {
                List<PdfRect> rects = new ArrayList<>();
                for (PdfTextMatch match : matches) {
                    rects.addAll(page.charRects(match.startChar(), match.charCount()));
                }
                showPage(index);
                pageView.highlight(rects);
                return;
            }
        }
        pageView.highlight(List.of());
        error("\"" + text + "\" was not found.");
    }

    private void updateLabels() {
        if (doc != null) {
            String label = doc.pageLabel(pageIndex).orElse(null);
            pageLabel.setText((pageIndex + 1) + " / " + doc.pageCount() + (label != null ? " (" + label + ")" : ""));
        }
        zoomLabel.setText(Math.round(ZOOMS[zoomIndex] * 100) + "%");
    }

    private void error(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message);
        alert.initOwner(stage);
        alert.showAndWait();
    }

    private static Button button(String text, Runnable action) {
        Button button = new Button(text);
        button.setOnAction(e -> action.run());
        return button;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
