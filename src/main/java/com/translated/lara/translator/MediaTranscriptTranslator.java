package com.translated.lara.translator;

import com.translated.lara.errors.LaraException;
import com.translated.lara.errors.S3Exception;
import com.translated.lara.net.HttpParams;
import com.translated.lara.net.LaraClient;
import com.translated.lara.net.S3Client;

import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Shared implementation of the media transcript routes ({@code /v2/audio}, {@code /v2/video}):
 * S3 upload, transcript translation, status, transcript retrieval and download.
 *
 * @param <T> job type returned by the media routes (e.g. {@link Audio} or {@link Video})
 */
class MediaTranscriptTranslator<T> {
    private final LaraClient client;
    private final S3Client s3Client;
    private final String basePath;
    private final Class<T> jobClass;

    /**
     * @param client   an instance of {@link LaraClient} configured with credentials and API endpoint
     * @param basePath API route prefix of the media resource (e.g. {@code /v2/audio})
     * @param jobClass class the job responses of the media resource are parsed into
     */
    MediaTranscriptTranslator(LaraClient client, String basePath, Class<T> jobClass) {
        this.client = client;
        this.s3Client = new S3Client();
        this.basePath = basePath;
        this.jobClass = jobClass;
    }

    LaraClient client() {
        return client;
    }

    String basePath() {
        return basePath;
    }

    T uploadForTranscription(
            File file,
            String filename,
            String source,
            String target,
            AudioTranscriptOptions options
    ) throws LaraException, S3Exception {
        S3UploadParams s3Params = uploadToS3(file, filename);

        HttpParams<Object> params = (options == null ? new HttpParams<>() : options.toParams())
                .set("target", target)
                .set("source", source)
                .set("s3key", s3Params.getS3Key());

        return client.post(
                basePath + "/translate-transcript",
                params.build(),
                null,
                noTraceHeaders(options == null ? null : options.getNoTrace())
        ).as(jobClass);
    }

    T status(String id) throws LaraException {
        return client.get(basePath + "/" + id).as(jobClass);
    }

    InputStream download(String id, SubtitleDownloadOptions options) throws LaraException, S3Exception {
        String query = options == null ? "" : options.toParams().toQueryString();
        String path = basePath + "/" + id + "/download-url" + (query.isEmpty() ? "" : "?" + query);

        String downloadUrl = client.get(path)
                .as(Map.class)
                .get("url")
                .toString();

        return s3Client.download(downloadUrl);
    }

    AudioTextResult getTranslatedTranscript(String id) throws LaraException {
        String path = basePath + "/" + id + "/translated-transcript";
        return client.get(path).as(AudioTextResult.class);
    }

    /**
     * Retrieves the presigned upload URL and uploads the media file to S3.
     *
     * @param file     media file to upload
     * @param filename filename to send to the upload-url endpoint
     * @return the S3 upload parameters, including the uploaded object key
     * @throws LaraException if an error occurs while retrieving the upload URL
     * @throws S3Exception   if an error occurs while uploading the file to S3
     */
    S3UploadParams uploadToS3(
            File file,
            String filename
    ) throws LaraException, S3Exception {
        S3UploadParams s3Params = client.get(
                basePath + "/upload-url?" + new HttpParams<String>()
                        .set("filename", filename)
                        .toQueryString()
        ).as(S3UploadParams.class);

        s3Client.upload(s3Params.getUrl(), s3Params.getFields(), file);
        return s3Params;
    }

    static Map<String, String> noTraceHeaders(Boolean noTrace) {
        Map<String, String> headers = new HashMap<>();

        if (Boolean.TRUE.equals(noTrace)) {
            headers.put("X-No-Trace", "true");
        }

        return headers;
    }
}
