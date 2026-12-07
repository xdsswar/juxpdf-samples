package xss.it.samples.parallel;

import xss.it.pdf.PdfDocument;
import xss.it.pdf.exceptions.PdfCancelledException;
import xss.it.pdf.render.PdfRenderOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Renders the pages of one document on several threads, then shows how to cancel a render.
 * Reading a document from many threads is safe. Editing it is not.
 */
public final class ParallelRendering {

    public static void main(String[] args) throws Exception {
        Path file = Path.of(args.length > 0 ? args[0] : "files/report.pdf");
        Path out = Files.createDirectories(Path.of("out", "parallel-rendering"));

        int threads = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(threads);

        try (PdfDocument doc = PdfDocument.open(file)) {
            long start = System.nanoTime();

            List<Future<Path>> jobs = new ArrayList<>();
            for (int i = 0; i < doc.pageCount(); i++) {
                int index = i;
                jobs.add(pool.submit(() -> {
                    Path target = out.resolve("page-" + (index + 1) + ".png");
                    doc.page(index).renderAtScale(2.0f).write(target);
                    return target;
                }));
            }
            for (Future<Path> job : jobs) {
                System.out.println("wrote " + job.get());
            }
            System.out.printf("%d pages on %d threads in %d ms%n",
                    doc.pageCount(), threads, (System.nanoTime() - start) / 1_000_000);

            // A viewer that zooms twice in a row does not want the first render any more.
            // cancelWhen is checked while the page is drawn; returning true stops it.
            AtomicBoolean superseded = new AtomicBoolean(true);
            PdfRenderOptions options = PdfRenderOptions.defaults().cancelWhen(superseded::get);
            try {
                doc.page(0).render(2480, 3508, options);
            } catch (PdfCancelledException e) {
                System.out.println("render cancelled, as asked");
            }
        } finally {
            pool.shutdown();
        }
    }

    private ParallelRendering() {
    }
}
