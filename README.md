# Lara Java SDK

[![Java Version](https://img.shields.io/badge/java-8+-blue.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

This SDK empowers you to build your own branded translation AI leveraging our translation fine-tuned language model. 

All major translation features are accessible, making it easy to integrate and customize for your needs. 

## 🌍 **Features:**
- **Text Translation**: Single strings, multiple strings, and complex text blocks
- **Document Translation**: Word, PDF, and other document formats with status monitoring
- **Audio Translation**: Audio files with status monitoring
- **Video Transcripts**: Translated transcripts and SRT/VTT subtitles from video files
- **Translation Memory**: Store and reuse translations for consistency, with async import/export
- **Glossaries**: Enforce terminology standards across translations
- **Styleguides**: Apply custom translation style rules with detailed change reasoning
- **Language Detection**: Automatic source language identification
- **Profanity Detection & Handling**: Detect profanities in source and/or target text, and hide or avoid them in translation
- **Advanced Options**: Translation instructions, reasoning, and more

## 📚 Documentation

Lara's SDK full documentation is available at [https://developers.laratranslate.com/](https://developers.laratranslate.com/)

## 🚀 Quick Start

### Installation

Add the dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>com.translated.lara</groupId>
    <artifactId>lara-sdk</artifactId>
    <version>1.4.2</version>
</dependency>
```

Or for Gradle, add to your `build.gradle`:

```groovy
implementation 'com.translated.lara:lara-sdk:1.4.2'
```

### Basic Usage

```java
import com.translated.lara.Credentials;
import com.translated.lara.translator.Translator;
import com.translated.lara.translator.TextResult;
import com.translated.lara.errors.LaraException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Example {
    public static void main(String[] args) {
        // Set your credentials using environment variables (recommended)
        Credentials credentials = new Credentials(
            System.getenv("LARA_ACCESS_KEY_ID"),
            System.getenv("LARA_ACCESS_KEY_SECRET")
        );

        // Create translator instance
        Translator lara = new Translator(credentials);

        try {
            // Simple text translation
            TextResult result = lara.translate("Hello, world!", "en-US", "fr-FR");
            
            System.out.println("Translation: " + result.getTranslation());
            // Output: Translation: Bonjour, le monde !
        } catch (LaraException e) {
            System.err.println("Translation error: " + e.getMessage());
        }
    }
}
```

## 📖 Examples

The `examples/` directory contains comprehensive examples for all SDK features.

**All examples use environment variables for credentials, so set them first:**
```bash
export LARA_ACCESS_KEY_ID="your-access-key-id"
export LARA_ACCESS_KEY_SECRET="your-access-key-secret"
```

### Text Translation
- **[TextTranslation.java](examples/TextTranslation.java)** - Complete text translation examples
  - Single string translation
  - Multiple strings translation  
  - Translation with instructions
  - TextBlocks translation (mixed translatable/non-translatable content)
  - Auto-detect source language
  - Advanced translation options
  - Profanity detection and handling
  - Translation with styleguides
  - Get available languages
  - Detect language

```bash
cd examples
javac -cp ../target/classes:../target/dependency/* TextTranslation.java
java -cp .:../target/classes:../target/dependency/* TextTranslation
```

### Document Translation
- **[DocumentTranslation.java](examples/DocumentTranslation.java)** - Document translation examples
  - Basic document translation
  - Advanced options with memories and glossaries
  - Step-by-step translation with status monitoring
  - Document translation with a styleguide and its change report

```bash
cd examples
javac -cp ../target/classes:../target/dependency/* DocumentTranslation.java
java -cp .:../target/classes:../target/dependency/* DocumentTranslation
```

### Audio Translation
- **[AudioTranslation.java](examples/AudioTranslation.java)** - Audio translation examples
  - Basic audio translation
  - Advanced options with memories and glossaries
  - Step-by-step translation with status monitoring

```bash
cd examples
javac -cp ../target/classes:../target/dependency/* AudioTranslation.java
java -cp .:../target/classes:../target/dependency/* AudioTranslation
```

### Video Transcript Translation
- **[VideoTranscriptTranslation.java](examples/VideoTranscriptTranslation.java)** - Video transcript examples
  - Upload an MP4 for transcript translation
  - Poll the job status
  - Retrieve the translated transcript and save VTT subtitles

```bash
cd examples
javac -cp ../target/classes:../target/dependency/* VideoTranscriptTranslation.java
java -cp .:../target/classes:../target/dependency/* VideoTranscriptTranslation
```

### Translation Memory Management
- **[MemoriesManagement.java](examples/MemoriesManagement.java)** - Memory management examples
  - Create, list, update, delete memories
  - Add individual translations
  - Multiple memory operations
  - TMX file import with progress monitoring
  - Async TMX import with callback URL
  - Async memory export with callback URL
  - Translation deletion
  - Translation with TUID and context

```bash
cd examples
javac -cp ../target/classes:../target/dependency/* MemoriesManagement.java
java -cp .:../target/classes:../target/dependency/* MemoriesManagement
```

### Glossary Management
- **[GlossariesManagement.java](examples/GlossariesManagement.java)** - Glossary management examples
  - Create, list, update, delete glossaries
  - CSV and TBX import with status monitoring
  - Glossary export (sync and async)
  - Glossary terms count
  - Import status checking

```bash
cd examples
javac -cp ../target/classes:../target/dependency/* GlossariesManagement.java
java -cp .:../target/classes:../target/dependency/* GlossariesManagement
```

### Styleguide Management
- **[StyleguidesManagement.java](examples/StyleguidesManagement.java)** - Styleguide CRUD examples
  - Create, list, get, update, delete styleguides

```bash
cd examples
export LARA_ACCESS_KEY_ID="your-access-key-id"
export LARA_ACCESS_KEY_SECRET="your-access-key-secret"

javac -cp ../target/classes:../target/dependency/* StyleguidesManagement.java
java -cp .:../target/classes:../target/dependency/* StyleguidesManagement
```

## 🔧 API Reference

### Core Components

### 🔐 Authentication

The SDK supports authentication via access key and secret:

```java
Credentials credentials = new Credentials("your-access-key-id", "your-access-key-secret");
Translator lara = new Translator(credentials);
```

**Environment Variables (Recommended):**
```bash
export LARA_ACCESS_KEY_ID="your-access-key-id"
export LARA_ACCESS_KEY_SECRET="your-access-key-secret"
```

```java
Credentials credentials = new Credentials(
    System.getenv("LARA_ACCESS_KEY_ID"),
    System.getenv("LARA_ACCESS_KEY_SECRET")
);
```


#### Startup Authentication

By default the SDK authenticates lazily — the token is fetched on the first request. If you'd rather not pay that latency on the first call, enable startup authentication so the token is fetched in the background as soon as a `Translator` (or `LaraClient`) is created:

```java
Translator lara = new Translator(
    credentials,
    new ClientOptions().setAuthenticateOnStartup(true)
);
```

When enabled, authentication runs on a background daemon thread after a short random delay (0–1000 ms); the delay staggers many clients created at once so they don't all hit the auth endpoint simultaneously. It is best-effort — if it fails, the first real request re-attempts and surfaces any error.

### 🌍 Translator

```java
// Create translator with credentials
Translator lara = new Translator(credentials);
```

#### Text Translation

```java
// Basic translation
TextResult result = lara.translate("Hello", "en-US", "fr-FR");

// Multiple strings
String[] texts = {"Hello", "World"};
TextResult result = lara.translate(texts, "en-US", "fr-FR");

// TextBlocks (mixed translatable/non-translatable content)
TextBlock[] textBlocks = {
    new TextBlock("Translatable text", true),
    new TextBlock("<br>", false),  // Non-translatable HTML
    new TextBlock("More translatable text", true),
};
TextResult result = lara.translateBlocks(textBlocks, "en-US", "fr-FR");

// With advanced options
TranslateOptions options = new TranslateOptions()
    .setInstructions("Formal tone")
    .setAdaptTo("memory-id")  // Replace with actual memory IDs
    .setGlossaries("glossary-id")  // Replace with actual glossary IDs
    .setStyle(TranslationStyle.FLUID)
    .setTimeoutMs(10000L);

TextResult result = lara.translate("Hello", "en-US", "fr-FR", options);
```

#### Reasoning Effort

Set `reasoningEffort` to `low`, `medium`, or `high` to control translation reasoning effort.
Reasoning must be enabled. Omit the option to use the server default; the API
validates the combination.

```java
TranslateOptions options = new TranslateOptions()
    .setReasoning(true)
    .setReasoningEffort(ReasoningEffort.HIGH);
TextResult result = lara.translate("Hello", "en-US", "it-IT", options);
```

#### Text Translation with Image Context

Pass `setImageContext` to use an image as visual context for translating text, with reasoning enabled:

```java
TranslateOptions options = new TranslateOptions()
    .setReasoning(true)
    .setImageContext(new ImageContext("https://example.com/storefront.png"));
TextResult result = lara.translate("Open", "en-US", "it-IT", options);
System.out.println(result.getTranslation());

if (result.getWarnings() != null && result.getWarnings().getReasoning() != null) {
    for (ReasoningWarning warning : result.getWarnings().getReasoning().getWarnings()) {
        System.err.println(warning.getCode() + ": " + warning.getMessage());
    }
}
```

You can also supply a single-element array or an inline image:

```java
String encoded = java.util.Base64.getEncoder().encodeToString(
    java.nio.file.Files.readAllBytes(java.nio.file.Paths.get("storefront.png")));
options.setImageContext(java.util.Collections.singletonList(
    new ImageContext("data:image/png;base64," + encoded)));
```

The API accepts at most one image: an HTTPS URL or a base64 PNG, JPEG or WebP data
URL. Inline images must match their declared MIME type and contain at most 5 MiB
of decoded data; the serialized request body is limited to 16 MiB. Omitting
`setImageContext` or passing `setImageContext(new ImageContext[0])` preserves text-only behavior. Validation is performed
by the API, which returns 400 for invalid input and 413 for size violations.

If the image cannot be used, the server may retry the entire request with reasoning
without images. The result then includes an `image_context_unavailable` warning
under `warnings.reasoning.warnings` in the API response, exposed by the typed warning
models shown above. `warnings.reasoning.applied` is `true` when reasoning succeeds
without images, or `false` (with an error containing `statusCode` and `message`) when
the server falls back to standard translation. Reference retrieval and prosa failures
are available under `warnings.references` and `warnings.prosa`.

#### Quality Estimation

Use `qualityEstimation()` to score how well a translation matches its source. Pass a single sentence/translation pair to get a single result, or two parallel lists to get one result per pair.

```java
// Single pair
QualityEstimationResult single = lara.qualityEstimation(
    "en-US",
    "it-IT",
    "Hello, how are you today?",
    "Ciao, come stai oggi?"
);
System.out.println(single.getScore()); // e.g. 0.768

// Batch
List<QualityEstimationResult> batch = lara.qualityEstimation(
    "en-US",
    "it-IT",
    Arrays.asList("Good morning.", "The weather is nice."),
    Arrays.asList("Buongiorno.", "Il tempo è bello.")
);
System.out.println(batch.stream().map(QualityEstimationResult::getScore).collect(java.util.stream.Collectors.toList())); // e.g. [0.751, 0.713]
```

#### Profanity Detection and Handling

Use `setProfanitiesDetect` and `setProfanitiesHandling` together to control how profanities are detected and handled.

- `ProfanitiesDetect.TARGET` — detect profanities in the translated text only
- `ProfanitiesDetect.SOURCE_TARGET` — detect in both source and target text
- `ProfanitiesHandling.DETECT` — report profanities without modifying the translation
- `ProfanitiesHandling.HIDE` — replace detected profanities with asterisks (default when detect is set)
- `ProfanitiesHandling.AVOID` — instruct the model not to generate profanities

```java
TranslateOptions options = new TranslateOptions()
    .setProfanitiesDetect(ProfanitiesDetect.SOURCE_TARGET)
    .setProfanitiesHandling(ProfanitiesHandling.DETECT);

TextResult result = lara.translate("Don't be such a tool.", "en-US", "it-IT", options);

TextResult.ProfanitiesResult profanities = result.getProfanitiesResult();
// profanities.getTarget() — detection result for the translated text
// profanities.getSource() — detection result for the source text (only with SOURCE_TARGET)
```

### 📖 Document Translation
#### Simple document translation

```java
File inputFile = new File("/path/to/your/document.txt");  // Replace with actual file path
InputStream fileStream = lara.documents.translate(inputFile, "document.txt", "en-US", "fr-FR");

// With options
DocumentTranslateOptions options = new DocumentTranslateOptions()
    .setAdaptTo("memory-id")  // Replace with actual memory IDs
    .setGlossaries("glossary-id")  // Replace with actual glossary IDs
    .setStyle(TranslationStyle.FLUID)
    .setNoTrace(false);

InputStream fileStream = lara.documents.translate(inputFile, "document.txt", "en-US", "fr-FR", options);
```
#### Document translation with reasoning

Set `reasoning` to translate the document with Lara Think. `reasoningEffort` accepts `LOW`, `MEDIUM`, or `HIGH`.
Reasoning must be enabled. Omit the option to use the server default; the API
validates the combination. Both `DocumentUploadOptions` and `DocumentTranslateOptions` accept these options.

```java
DocumentTranslateOptions reasoningOptions = new DocumentTranslateOptions()
    .setReasoning(true)
    .setReasoningEffort(ReasoningEffort.HIGH);

InputStream reasonedStream = lara.documents.translate(inputFile, "en-US", "fr-FR", reasoningOptions);
```

### Document translation with status monitoring
#### Document upload
```java
//Optional: upload options
DocumentUploadOptions uploadOptions = new DocumentUploadOptions()
    .setAdaptTo("memory-id")  // Replace with actual memory IDs
    .setGlossaries("glossary-id")  // Replace with actual glossary IDs
    .setNoTrace(false);

Document document = lara.documents.upload(inputFile, "document.txt", "en-US", "fr-FR", uploadOptions);
```
#### Document translation status monitoring
```java
String status = lara.documents.status(document.getId());
```
#### Download translated document
```java
InputStream fileStream = lara.documents.download(document.getId());
```

#### Document styleguides

Set `LARA_STYLEGUIDE_ID` and the SDK credentials. Place `sample_document.docx` in the `examples` directory and compile the example as shown above. From that directory, pass `styleguide` to run only Example 4.

```bash
java -cp ".:../target/classes:../target/dependency/*" DocumentTranslation styleguide
```

Pass a styleguide ID when uploading or translating a document. The optional explanation language controls the language used to describe edits.

```java
DocumentUploadOptions options = new DocumentUploadOptions()
        .setStyleguideId(styleguideId)
        .setStyleguideExplanationLanguage("en");
Document document = lara.documents.upload(new File("hello.txt"), "en", "it", options);
```

Once the document is translated, use the report method with just the document ID to retrieve changes by segment index. Enable verbose mode to include available memory and glossary matches for each translation block.

```java
for (DocumentStyleguideSegment segment : lara.documents.getStyleguideReport(document.getId(), true).values()) {
    DocumentStyleguideSegment.Results results = segment.getStyleguideResults();
    if (results == null) continue;
    for (StyleguideChange change : results.getChanges())
        System.out.println(change.getOriginalTranslation() + " -> " + change.getRefinedTranslation()
                + " (" + change.getExplanation() + ")");
}
```

### 🖼️ Image Translation

```java
File image = new File("/path/to/your/image.png"); // Replace with actual file path

// Translate image and receive a translated image stream
ImageTranslateOptions options = new ImageTranslateOptions()
    .setModel(ImageTranslationModel.GENERATIVE_FAST)
    .setStyle(TranslationStyle.FAITHFUL);

try (InputStream translatedImage = lara.images.translate(image, "en", "fr", options)) {
    Files.copy(translatedImage, Paths.get("translated.png"));
}

// Request complete layout metadata for classic rendering
ImageTextTranslateOptions textOptions = new ImageTextTranslateOptions()
    .setIncludeLayout(true);

ImageTextResult textBlocks = lara.images.translateText(image, "en", "fr", textOptions);
List<ImageLayoutParagraph> editedParagraphs = new ArrayList<>();
for (ImageParagraph paragraph : textBlocks.getParagraphs()) {
    editedParagraphs.add((ImageLayoutParagraph) paragraph);
}

// Replace the first translation while preserving its geometry and text styling
if (!editedParagraphs.isEmpty()) {
    ImageLayoutParagraph first = editedParagraphs.get(0);
    editedParagraphs.set(0, new ImageLayoutParagraph(first.getText(), "Bonjour le monde !",
        first.getBbox(), first.getLinesBboxes(), first.getTextInfo(), first.getAlignment()));
}

try (InputStream rendered = lara.images.renderTranslated(image, textBlocks.getSourceLanguage(),
        "fr", editedParagraphs, ImageTranslationModel.OVERLAY)) {
    Files.copy(rendered, Paths.get("edited-overlay.png"));
}

// Generative models accept text-only paragraphs. Omit model for generative_fast.
// To choose explicitly, pass ImageGenerativeModel.GENERATIVE or GENERATIVE_FAST.
List<ImageParagraph> textOnlyParagraphs = new ArrayList<>();
for (ImageParagraph paragraph : editedParagraphs) {
    textOnlyParagraphs.add(new ImageParagraph(paragraph.getText(), paragraph.getTranslation()));
}
try (InputStream rendered = lara.images.renderTranslated(image, null, "fr", textOnlyParagraphs)) {
    Files.copy(rendered, Paths.get("edited-generative.png"));
}
```

Set `reasoning` to translate the image text with Lara Think, using the image as context. `reasoningEffort`
accepts `LOW`, `MEDIUM`, or `HIGH`. Reasoning must be enabled. Omit the option to use the server default;
the API validates the combination. Both `ImageTranslateOptions` and `ImageTextTranslateOptions` accept these options.

```java
ImageTranslateOptions reasoningOptions = new ImageTranslateOptions()
    .setReasoning(true)
    .setReasoningEffort(ReasoningEffort.MEDIUM);

try (InputStream translatedImage = lara.images.translate(image, "en", "fr", reasoningOptions)) {
    Files.copy(translatedImage, Paths.get("translated-reasoning.png"));
}
ImageTextResult reasonedText = lara.images.translateText(image, "en", "fr",
    new ImageTextTranslateOptions().setReasoning(true));
```

`renderTranslated(image, source, target, paragraphs, model)` renders supplied translations without translating
them again. Pass `null` for `source` to omit the source language. Omit `model` to use the API
default, `generative_fast`. A shorter `renderTranslated(image, target, paragraphs)` overload omits both.
The returned `InputStream` must be closed by the caller; the same input `File` can be reused across requests.

Both model overloads also accept a trailing `Boolean noTrace` argument, matching Node's parameter order:
`renderTranslated(image, source, target, paragraphs, model, noTrace)`. Set it to `true` to send
`X-No-Trace: true`; `false`, `null`, or omitting the argument leaves the header unset.

To use the default model with tracing control, call
`renderTranslated(image, source, target, paragraphs, boolean noTrace)`. This accepts both text-only and
layout paragraphs without a model argument. For layout paragraphs, a literal `null` model is ambiguous
between the two enum overloads; use this overload instead.

```java
try (InputStream rendered = lara.images.renderTranslated(image, "en", "fr", textOnlyParagraphs,
        true)) {
    Files.copy(rendered, Paths.get("edited-no-trace.png"));
}
```

| Model argument | Paragraph type |
| --- | --- |
| `ImageTranslationModel` (including `OVERLAY` and `INPAINTING`) | `List<? extends ImageLayoutParagraph>` |
| `ImageGenerativeModel.GENERATIVE` or `.GENERATIVE_FAST` | `List<? extends ImageParagraph>` |
| Omitted | `List<? extends ImageParagraph>` |

The overloads enforce paragraph types at compile time. `ImageLayoutParagraph` extends `ImageParagraph` and
requires `text`, `translation`, `bbox`, `linesBboxes`, `textInfo`, and `alignment` constructor arguments.
Passing `List<ImageParagraph>` with `ImageTranslationModel.OVERLAY` or `.INPAINTING` does not compile.
Use `ImageGenerativeModel` to explicitly select a generative model with text-only paragraphs. The existing
`ImageTranslationModel` enum is unchanged; since its values can select either family, its rendering overload
always requires layout paragraphs. This also applies to variables of that enum type.

`ImageParagraph` contains `text`, `translation`, `adaptedToMatches`, and `glossariesMatches`. Its existing
constructor and match getters remain available; use `new ImageParagraph(text, translation)` for text-only
rendering. `ImageLayoutParagraph` extends it with `bbox`, `linesBboxes`, `textInfo`, and `alignment`.
Both paragraph types can be used with generative models. `ImageBBox` contains `topLeft`, `topRight`,
`bottomRight`, and `bottomLeft` as integer `[x, y]` arrays. `ImageTextInfo` contains `direction` (`ltr`, `rtl`,
or `ttb`), `textColor`, and `backgroundColor`; alignment is `left`, `center`, or `right`.

`setIncludeLayout(true)` sends `include_layout=true` to `POST /v2/images/translate-text`.
**The API returns layout only when this option is explicitly `true`.** `ImageTextResult` continues to return
`List<ImageParagraph>`, with entries deserialized according to the response:

| `includeLayout` | Response paragraphs |
| --- | --- |
| Omitted, `null`, or `false` | `ImageParagraph`, without layout |
| `true` | `ImageLayoutParagraph` with complete layout metadata |

When `includeLayout=true`, every paragraph has the geometry and text styling required by classic rendering
models and can be cast to `ImageLayoutParagraph`. Omitting the option omits the parameter; `false` explicitly
disables layout. `verbose=true` alone does not enable layout.

`setVerbose(true)` independently requests memory and glossary matches, which remain optional on either
paragraph class. Rendering excludes these matches and converts layout properties to the API's snake_case
JSON fields. Paragraph contents are validated by the API: classic models require complete layout, and
generative models accept text only or complete layout. Partial layout and null required values are invalid
and reported through the usual `LaraApiException` handling.

### 🎵 Audio Translation
#### Simple audio translation
```java
File inputFile = new File("/path/to/your/audio.mp3");
InputStream audioStream = lara.audio.translate(inputFile, "en-US", "fr-FR");

// With options
AudioUploadOptions options = new AudioUploadOptions()
    .setAdaptTo("memory-id")  // Replace with actual memory IDs
    .setGlossaries("glossary-id")  // Replace with actual glossary IDs
    .setStyle(TranslationStyle.FLUID)
    .setNoTrace(false);

InputStream audioStream = lara.audio.translate(inputFile, "en-US", "fr-FR", options);
```
#### Audio translation with status monitoring
#### Audio upload
```java
AudioUploadOptions uploadOptions = new AudioUploadOptions()
    .setAdaptTo("memory-id")  // Replace with actual memory IDs
    .setGlossaries("glossary-id")  // Replace with actual glossary IDs
    .setNoTrace(false);

Audio audio = lara.audio.upload(inputFile, "en-US", "fr-FR", uploadOptions);
```
#### Audio translation status monitoring
```java
Audio status = lara.audio.status(audio.getId());
```
#### Download translated audio
```java
InputStream audioStream = lara.audio.download(audio.getId());
```

### 🎬 Video Transcript Translation
#### Video upload for transcription
```java
File videoFile = new File("/path/to/your/video.mp4");
Video video = lara.video.uploadForTranscription(videoFile, "en-US", "fr-FR");
```
#### Video status monitoring and translated transcript
```java
Video status = lara.video.status(video.getId());
MediaTextResult transcript = lara.video.getTranslatedTranscript(video.getId());
for (MediaTextSegment segment : transcript.getSegments()) {
    System.out.println(segment.getStart() + "-" + segment.getEnd() + ": " + segment.getTranslation());
}
```
`MediaTextResult` and `MediaTextSegment` are the transcript types shared by audio and video;
`lara.audio` keeps returning the concrete `AudioTextResult` / `AudioTextSegment`, which implement them.
#### Download subtitles
```java
// Without options the API returns its default subtitle format
InputStream subtitles = lara.video.download(video.getId());

// Explicit format: SubtitleFormat.SRT or SubtitleFormat.VTT
InputStream vtt = lara.video.download(video.getId(),
    new SubtitleDownloadOptions().setOutputFormat(SubtitleFormat.VTT));
```

### 🧠 Memory Management

List memories with optional name filtering and pagination:

`listPaginated` supports optional pagination. Called without options, with `null`, or with
`search`, `page` and `size` all unset, it returns the complete list of memories without pagination.
Providing `search`, `page` or `size` enables pagination.

```java
// No query options: listPaginated returns the complete list of memories without pagination.
CollectionResult<Memory> memoryResult = lara.memories.listPaginated();
List<Memory> memories = memoryResult.getItems();
long memoryTotal = memoryResult.getTotal();

// Providing page or size enables pagination (page starts at 1; size: 1-200).
// The missing parameter defaults to page 1 or size 20.
CollectionResult<Memory> memoryPage = lara.memories.listPaginated(new ResourceQueryOptions().setPage(2).setSize(50));
CollectionResult<Memory> memoryDefaultSize = lara.memories.listPaginated(new ResourceQueryOptions().setPage(2));
CollectionResult<Memory> memoryFirstPage = lara.memories.listPaginated(new ResourceQueryOptions().setSize(50));

// Pass search to filter by displayed name (case- and accent-insensitive).
// It matches substrings and preserves spaces.
// Combine search with page and size to paginate matching results.
// If omitted, page defaults to 1 and size to 20.
CollectionResult<Memory> memorySearch = lara.memories.listPaginated(new ResourceQueryOptions()
    .setSearch("Marketing")
    .setPage(2)
    .setSize(50));

// list() is deprecated; use listPaginated() instead.
```

Import `ResourceQueryOptions` and `CollectionResult` from `com.translated.lara.translator`.
`getTotal()` counts all matching memories, including when the requested page is empty.
`getPage()` and `getSize()` describe the current page and are `null` when pagination is disabled.

```java
// Create memory
Memory memory = lara.memories.create("MyMemory");

// Create memory with external ID (MyMemory integration)
Memory memory = lara.memories.create("Memory from MyMemory", "aabb1122");  // Replace with actual external ID

// Important: To update/overwrite a translation unit you must provide a tuid. Calls without a tuid always create a new unit and will not update existing entries.
// Add translation to single memory
MemoryImport memoryImport = lara.memories.addTranslation("mem_1A2b3C4d5E6f7G8h9I0jKl", "en-US", "fr-FR", "Hello", "Bonjour", "greeting_001");

// Add translation to multiple memories
List<String> memoryIds = Arrays.asList("mem_1A2b3C4d5E6f7G8h9I0jKl", "mem_2XyZ9AbC8dEf7GhI6jKlMn");  // Replace with actual memory IDs
MemoryImport memoryImport = lara.memories.addTranslation(memoryIds, "en-US", "fr-FR", "Hello", "Bonjour", "greeting_002");

// Add with context
MemoryImport memoryImport = lara.memories.addTranslation(
        "mem_1A2b3C4d5E6f7G8h9I0jKl", "en-US", "fr-FR", "Hello", "Bonjour", "tuid", 
        "sentenceBefore", "sentenceAfter"
);

// TMX import from file
File tmxFile = new File("/path/to/your/memory.tmx");  // Replace with actual TMX file path
MemoryImport memoryImport = lara.memories.importTmx("mem_1A2b3C4d5E6f7G8h9I0jKl", tmxFile);

// Delete translation
// Important: if you omit tuid, all entries that match the provided fields will be removed
MemoryImport deleteJob = lara.memories.deleteTranslation(
        "mem_1A2b3C4d5E6f7G8h9I0jKl", "en-US", "fr-FR", "Hello", "Bonjour", "greeting_001"
);

// Wait for import completion (timeout in MILLISECONDS)
MemoryImport completedImport = lara.memories.waitForImport(memoryImport, 300000L); // 5 minutes

// TMX import with callback URL (async notification instead of polling)
MemoryImport asyncImport = lara.memories.importTmx("mem_1A2b3C4d5E6f7G8h9I0jKl", tmxFile, "https://your-server.example.com/callback");

// Async memory export — result delivered to callback URL
MemoryExport exportJob = lara.memories.exportAsync("mem_1A2b3C4d5E6f7G8h9I0jKl", "https://your-server.example.com/callback");

// Async export with specific format
MemoryExport exportTmxJob = lara.memories.exportAsync("mem_1A2b3C4d5E6f7G8h9I0jKl", "https://your-server.example.com/callback", Memory.ExportFormat.TMX);

// Share with the account or a group; shares can be renamed, listed, and revoked
lara.memories.addAccountShare(memory.getId(), "Team memory");
lara.memories.renameAccountShare(memory.getId(), "Company memory");
lara.memories.addGroupShare(memory.getId(), "grp_1A2b3C4d5E6f7G8h9I0jKl", "Marketing memory");
MemoryShares shares = lara.memories.getShares(memory.getId());
lara.memories.revokeGroupShare(memory.getId(), "grp_1A2b3C4d5E6f7G8h9I0jKl");
lara.memories.revokeAccountShare(memory.getId());
```

### 📚 Glossary Management

List glossaries with optional name filtering and pagination:

`listPaginated` supports optional pagination. Called without options, with `null`, or with
`search`, `page` and `size` all unset, it returns the complete list of glossaries without pagination.
Providing `search`, `page` or `size` enables pagination.

```java
// No query options: listPaginated returns the complete list of glossaries without pagination.
CollectionResult<Glossary> glossaryResult = lara.glossaries.listPaginated();
List<Glossary> glossaries = glossaryResult.getItems();
long glossaryTotal = glossaryResult.getTotal();

// Providing page or size enables pagination (page starts at 1; size: 1-200).
// The missing parameter defaults to page 1 or size 20.
CollectionResult<Glossary> glossaryPage = lara.glossaries.listPaginated(new ResourceQueryOptions().setPage(2).setSize(50));
CollectionResult<Glossary> glossaryDefaultSize = lara.glossaries.listPaginated(new ResourceQueryOptions().setPage(2));
CollectionResult<Glossary> glossaryFirstPage = lara.glossaries.listPaginated(new ResourceQueryOptions().setSize(50));

// Pass search to filter by displayed name (case- and accent-insensitive).
// It matches substrings and preserves spaces.
// Combine search with page and size to paginate matching results.
// If omitted, page defaults to 1 and size to 20.
CollectionResult<Glossary> glossarySearch = lara.glossaries.listPaginated(new ResourceQueryOptions()
    .setSearch("Marketing")
    .setPage(2)
    .setSize(50));

// list() is deprecated; use listPaginated() instead.
```

Import `ResourceQueryOptions` and `CollectionResult` from `com.translated.lara.translator`.
`getTotal()` counts all matching glossaries, including when the requested page is empty.
`getPage()` and `getSize()` describe the current page and are `null` when pagination is disabled.

```java
// Create glossary
Glossary glossary = lara.glossaries.create("MyGlossary");

// Import a glossary file (use Glossary.Type.TBX for TBX files)
File glossaryFile = new File("/path/to/your/glossary.csv");
GlossaryImport glossaryImport = lara.glossaries.importFile(
        "gls_1A2b3C4d5E6f7G8h9I0jKl",
        glossaryFile,
        new GlossaryImportOptions().setContentType(Glossary.Type.CSV_TABLE_UNI));

// Omit options to use unidirectional CSV.
// A callback can be supplied independently:
// lara.glossaries.importFile(glossary.getId(), glossaryFile,
//         new GlossaryImportOptions().setCallbackUrl(callbackUrl));

// Add (or replace) individual terms to glossary
List<Map<String, String>> terms = Arrays.asList(
    Map.of("language", "fr-FR", "value", "Bonjour"),
    Map.of("language", "es-ES", "value", "Hola")
);
Object addResult = lara.glossaries.addOrReplaceEntry("gls_1A2b3C4d5E6f7G8h9I0jKl", terms, null);

// Remove a specific term from glossary
Map<String, String> termToRemove = Map.of("language", "fr-FR", "value", "Bonjour");
Object removeResult = lara.glossaries.deleteEntry("gls_1A2b3C4d5E6f7G8h9I0jKl", termToRemove, null);

// Check import status
GlossaryImport importStatus = lara.glossaries.getImportStatus("gls_1A2b3C4d5E6f7G8h9I0jKl");

// Wait for import completion
GlossaryImport completedImport = lara.glossaries.waitForImport(glossaryImport, 300000L); // 5 minutes

// Export glossary
String csvData = lara.glossaries.export("gls_1A2b3C4d5E6f7G8h9I0jKl", Glossary.Type.CSV_TABLE_UNI, "en-US");

// Async glossary export — returns a jobId; the result is delivered to your callback URL when ready
GlossaryExport exportJob = lara.glossaries.exportAsync(
        "gls_1A2b3C4d5E6f7G8h9I0jKl",
        "https://your-server.example.com/lara/export-callback",
        Glossary.Type.CSV_TABLE_UNI,
        "en-US");

// Get glossary terms count
GlossaryCounts counts = lara.glossaries.counts("gls_1A2b3C4d5E6f7G8h9I0jKl");

// Glossaries support the same account and group sharing workflow
lara.glossaries.addAccountShare(glossary.getId(), "Team glossary");
lara.glossaries.addGroupShare(glossary.getId(), "grp_1A2b3C4d5E6f7G8h9I0jKl", "Marketing glossary");
GlossaryShares glossaryShares = lara.glossaries.getShares(glossary.getId());
lara.glossaries.revokeGroupShare(glossary.getId(), "grp_1A2b3C4d5E6f7G8h9I0jKl");
lara.glossaries.revokeAccountShare(glossary.getId());
```

### 🎨 Styleguides

Styleguides let you apply custom translation style rules. They can be created, listed, retrieved, updated, and deleted through the SDK.

List styleguides with optional name filtering and pagination:

`listPaginated` supports optional pagination. Called without options, with `null`, or with
`search`, `page` and `size` all unset, it returns the complete list of styleguides without pagination.
Providing `search`, `page` or `size` enables pagination.

```java
// No query options: listPaginated returns the complete list of styleguides without pagination.
CollectionResult<Styleguide> styleguideResult = lara.styleguides.listPaginated();
List<Styleguide> styleguides = styleguideResult.getItems();
long styleguideTotal = styleguideResult.getTotal();

// Providing page or size enables pagination (page starts at 1; size: 1-200).
// The missing parameter defaults to page 1 or size 20.
CollectionResult<Styleguide> styleguidePage = lara.styleguides.listPaginated(new ResourceQueryOptions().setPage(2).setSize(50));
CollectionResult<Styleguide> styleguideDefaultSize = lara.styleguides.listPaginated(new ResourceQueryOptions().setPage(2));
CollectionResult<Styleguide> styleguideFirstPage = lara.styleguides.listPaginated(new ResourceQueryOptions().setSize(50));

// Pass search to filter by displayed name (case- and accent-insensitive).
// It matches substrings and preserves spaces.
// Combine search with page and size to paginate matching results.
// If omitted, page defaults to 1 and size to 20.
CollectionResult<Styleguide> styleguideSearch = lara.styleguides.listPaginated(new ResourceQueryOptions()
    .setSearch("Marketing")
    .setPage(2)
    .setSize(50));

// list() is deprecated; use listPaginated() instead.
```

Import `ResourceQueryOptions` and `CollectionResult` from `com.translated.lara.translator`.
`getTotal()` counts all matching styleguides, including when the requested page is empty.
`getPage()` and `getSize()` describe the current page and are `null` when pagination is disabled.

```java
// Get a specific styleguide by ID
Styleguide styleguide = lara.styleguides.get("stg_1A2b3C4d5E6f7G8h9I0jKl");

// Create a styleguide
Styleguide created = lara.styleguides.create("Formal EN", "Use formal register. Avoid contractions.");

// Update: pass null for fields to leave unchanged
Styleguide renamed = lara.styleguides.update(created.getId(), "Formal EN v2");
Styleguide contentUpdated = lara.styleguides.update(created.getId(), null, "Prefer active voice.");
Styleguide updated = lara.styleguides.update(created.getId(), "Formal EN v3", "Prefer active voice.");

// Share a styleguide and inspect visible account, group, and user shares
lara.styleguides.addGroupShare(created.getId(), "grp_1A2b3C4d5E6f7G8h9I0jKl", "Marketing styleguide");
StyleguideShares styleguideShares = lara.styleguides.getShares(created.getId());

// Delete a styleguide
Styleguide deleted = lara.styleguides.delete(created.getId());
```

#### Translate with a styleguide

```java
TranslateOptions options = new TranslateOptions()
    .setStyleguideId("stg_1A2b3C4d5E6f7G8h9I0jKl");  // Replace with actual styleguide ID

TextResult result = lara.translate("Hello, world!", "en-US", "it-IT", options);
```

#### Styleguide reasoning

Enable reasoning to see what the styleguide changed and why:

```java
TranslateOptions options = new TranslateOptions()
    .setStyleguideId("stg_1A2b3C4d5E6f7G8h9I0jKl")
    .setStyleguideReasoning(true)
    .setStyleguideExplanationLanguage("en-US");

TextResult result = lara.translate("Hello, world!", "en-US", "it-IT", options);

StyleguideResults sgResults = result.getStyleguideResults();
if (sgResults != null) {
    System.out.println("Original translation: " + sgResults.getOriginalTranslation());

    for (StyleguideChange change : sgResults.getChanges()) {
        System.out.println("Before: " + change.getOriginalTranslation());
        System.out.println("After:  " + change.getRefinedTranslation());
        System.out.println("Why:    " + change.getExplanation());
    }
}
```

### Translation Options

```java
public class TranslateOptions {
    setAdaptTo(String... memoryIds)             // Memory IDs to adapt to
    setGlossaries(String... glossaryIds)        // Glossary IDs to use
    setInstructions(String... instructions)     // Translation instructions
    setStyle(TranslationStyle style)            // Translation style (FLUID, FAITHFUL, CREATIVE)
    setContentType(String contentType)          // Content type (text/plain, text/html, etc.)
    setTimeoutMs(Long timeoutMs)                // Request timeout in milliseconds
    setSourceHint(String sourceHint)            // Hint for source language detection
    setStrictLanguages(Boolean strictLanguages) // If true, require support for exact source and target language variants (e.g. en-AU); otherwise, base language support (e.g. en) is sufficient.
    setNoTrace(Boolean noTrace)                 // Disable request tracing
    setVerbose(Boolean verbose)                 // Enable verbose response
    setProfanitiesDetect(ProfanitiesDetect d)   // Detect profanities in: TARGET or SOURCE_TARGET
    setProfanitiesHandling(ProfanitiesHandling h) // How to handle detected profanities: DETECT, HIDE, or AVOID
    setStyleguideId(String id)                  // Styleguide ID to apply
    setStyleguideReasoning(boolean enabled)     // Enable styleguide change reasoning
    setStyleguideExplanationLanguage(String lang) // Language for change explanations
}
```

### Language Codes

The SDK supports full language codes (e.g., `en-US`, `fr-FR`, `es-ES`) as well as simple codes (e.g., `en`, `fr`, `es`):

```java
// Full language codes (recommended)
TextResult result = lara.translate("Hello", "en-US", "fr-FR");

// Simple language codes
TextResult result = lara.translate("Hello", "en", "fr");
```

### 🌐 Supported Languages

The SDK supports all languages available in the Lara API. Use the `getLanguages()` method to get the current list:

```java
List<String> languages = lara.getLanguages();
System.out.println("Supported languages: " + String.join(", ", languages));
```

### Asset permissions

Memories, glossaries, styleguides, and their share entries expose `getPermissionMask()` from the API's `permission_mask` field. Masks use read (`r`), write (`w`), export (`e`), and share (`s`) positions; `-` means absent. Supported masks are `r---`, `rw--`, `r-e-`, `r--s`, `rwe-`, `rw-s`, `r-es`, and `rwes`.

On memory, glossary, and styleguide resources, `getPermissionMask()` is optional and is `null` when omitted by the API, including POST, PUT, and DELETE resource responses. GET list and detail responses report the combined effective mask from the caller's applicable shares. Resources embedded in GET `/shares` responses report the selected share's stored mask; individual share entries report their own required stored mask.

The legacy `permissions` field and its read/write compatibility API have been removed. Use `getPermissionMask()` to inspect the read, write, export, and share bits. Share-entry masks are required, matching the service contract. Resource masks remain optional.

## ⚙️ Configuration

### Error Handling

The SDK provides detailed error information:

```java
try {
    TextResult result = lara.translate("Hello", "en-US", "fr-FR");
    System.out.println("Translation: " + result.getTranslation());
} catch (LaraApiException e) {
    System.err.println("API Error [" + e.getStatusCode() + "]: " + e.getMessage());
    System.err.println("Error type: " + e.getType());
} catch (LaraException e) {
    System.err.println("SDK Error: " + e.getMessage());
}
```

## 📋 Requirements

- Java 8 or higher
- Maven or Gradle
- Valid Lara API credentials

## 🧪 Testing

Run the examples to test your setup:

```bash
# All examples use environment variables for credentials, so set them first:
export LARA_ACCESS_KEY_ID="your-access-key-id"
export LARA_ACCESS_KEY_SECRET="your-access-key-secret"
```

```bash
# Build the project
mvn clean compile dependency:copy-dependencies

# Run basic text translation example
cd examples
javac -cp ../target/classes:../target/dependency/* TextTranslation.java
java -cp .:../target/classes:../target/dependency/* TextTranslation
```

## 🏗️ Building from Source

```bash
# Clone the repository
git clone https://github.com/translated/lara-java.git
cd lara-java

# Build with Maven
mvn clean install
```

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

Happy translating! 🌍✨
