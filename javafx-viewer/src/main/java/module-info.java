module xss.it.samples.javafx {
    requires javafx.controls;
    requires xss.it.pdf;

    // JavaFX creates the Application instance reflectively.
    exports xss.it.samples.javafx to javafx.graphics;
}
