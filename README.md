# jux-pdf samples

Small, runnable programs that show how to use [jux-pdf](https://xssit.com/apps/jux-pdf), a PDF library
for Java with no native code and no dependencies.

Every sample uses the free edition, `it.xss:jux-pdf-free`, which resolves from the xssit.com Maven
repository without a token. The free jar views, renders, extracts text and tables, reads annotations,
fills forms, merges and reorders pages, and saves. Drawing and editing methods throw
`PdfLicenseException`; the `edition-check` sample shows what that looks like.

## Requirements

- Java 17 or newer
- Nothing else. The Gradle wrapper is included.

## Running a sample

Each folder is its own Gradle module. Run one by name:

```
./gradlew :render-pages:run
```

On Windows use `gradlew.bat`. Samples read from `files/` and write to `out/`, both at the repository
root. Most accept a path to your own PDF:

```
./gradlew :extract-text:run --args="C:/docs/invoice.pdf"
```

## The samples

| Module | What it shows |
|---|---|
| `edition-check` | Which jar is running, and what the free one does when asked to edit |
| `document-info` | Metadata, PDF version, page sizes, rotation and page labels |
| `fonts` | Fonts used, whether they are embedded, what stands in for the missing ones, saving embedded fonts |
| `render-pages` | Pages to PNG, JPEG, WebP and multi-page TIFF, by size, by scale or by region, with render options |
| `parallel-rendering` | Rendering one document on several threads, and cancelling a render that is no longer needed |
| `extract-text` | Reading-order text, layout-preserving text, text in a rectangle, structured text, Markdown |
| `search-text` | Search, character boxes, hit testing, and URLs found in the text |
| `extract-tables` | Tables to rows, CSV and JSON |
| `tagged-structure` | The structure tree of a tagged PDF: headings, paragraphs, tables |
| `content-objects` | The text, paths and images a page draws, and saving the images |
| `annotations` | Highlights, notes and other comments, hit testing, XFDF export |
| `links-and-bookmarks` | Bookmarks, links, named destinations and actions |
| `attachments` | Listing and saving embedded files |
| `layers` | Listing layers and rendering with some of them turned off |
| `fill-form` | Reading, filling and saving a form, and FDF export and import |
| `form-scripts` | Running the JavaScript inside a form: validation, calculation and formatting |
| `page-operations` | Merge, split, import, reorder, remove, reverse, duplicate and interleave pages |
| `save-options` | Classic, compact, linearized and incremental saves |
| `encrypted-documents` | Opening a password-protected file and reading its permissions |
| `signatures` | Verifying digital signatures, and what a tampered file reports |
| `standards-check` | Checking a file against PDF/A-2 and PDF/UA |
| `swing-viewer` | A Swing viewer with paging, zoom and search |
| `javafx-viewer` | The same viewer in JavaFX, as a module on the module path |

## Using jux-pdf in your own project

```groovy
repositories {
    maven { url = 'https://xssit.com/maven' }
}

dependencies {
    implementation 'it.xss:jux-pdf-free:1.3.0'

    // Only if you need to run form scripts
    implementation 'it.xss:jux-pdf-js:1.3.1'
}
```

`jux-pdf-free` brings in `jux-freetype`, `jux-harfbuzz` and `jux-imgcodecs` on its own. On the module
path, add `requires xss.it.pdf;` to your `module-info.java`.

The licensed jar has the same module name and the same API, so moving to it later means changing the
dependency and nothing in your code.

## The sample files

The PDFs in `files/` were made for these samples. The company, people and figures in them are made up.

| File | Used for |
|---|---|
| `report.pdf` | A tagged three-page report with a table, an image, links, bookmarks, page labels, annotations and an attachment |
| `floor-plan.pdf` | A drawing with three layers |
| `application-form.pdf` | A form with text fields, a combo box, radio buttons and a check box |
| `order-form.pdf` | A form with validation, calculation and formatting scripts |
| `protected.pdf` | AES-256 encrypted. The user password is `reader` |
| `signed.pdf` | Signed with a self-signed test certificate |

## License

Licensed under the jux-pdf licence: free for one individual's personal, non-commercial use, and a
commercial licence for companies and any commercial use. See [`LICENSE.md`](LICENSE.md) and the full
texts in [`legal/`](legal).

## Links

- Product page and licences: https://xssit.com/apps/jux-pdf
- Questions about licensing: contact@xssit.com
