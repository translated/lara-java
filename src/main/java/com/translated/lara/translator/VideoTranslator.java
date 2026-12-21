package com.translated.lara.translator;

import com.translated.lara.errors.LaraException;
import com.translated.lara.errors.S3Exception;
import com.translated.lara.net.LaraClient;

import java.io.File;
import java.io.InputStream;

/**
 * High-level client for creating translated transcripts and subtitles from video files using the LARA API.
 * <p>
 * This class encapsulates the flow of uploading to S3, starting the transcript translation,
 * polling the status, and retrieving the translated transcript or subtitles. Video jobs are
 * represented by {@link Video}; the transcript types ({@link AudioTranscriptOptions},
 * {@link SubtitleDownloadOptions}) are shared with the audio transcript routes; the translated
 * transcript is returned as the shared {@link MediaTextResult}.
 */
public class VideoTranslator {
    private final MediaTranscriptTranslator<Video> media;

    /**
     * Creates a new {@code VideoTranslator} using the provided LARA HTTP client.
     *
     * @param client an instance of {@link LaraClient} configured with credentials and API endpoint
     */
    public VideoTranslator(LaraClient client) {
        this.media = new MediaTranscriptTranslator<>(client, "/v2/video", Video.class);
    }

    /**
     * Uploads a video file and creates a translated transcript request for the target language.
     *
     * @param file   input video file
     * @param target ISO language code of the target language
     * @return a {@link Video} object representing the created transcript request
     * @throws LaraException if an error occurs on the LARA API side
     * @throws S3Exception   if an error occurs while uploading to S3
     */
    public Video uploadForTranscription(
            File file,
            String target
    ) throws LaraException, S3Exception {
        return media.uploadForTranscription(file, file.getName(), null, target, null);
    }

    /**
     * Uploads a video file and creates a translated transcript request.
     *
     * @param file   input video file
     * @param source ISO language code of the source language; may be {@code null} for auto-detection
     * @param target ISO language code of the target language
     * @return a {@link Video} object representing the created transcript request
     * @throws LaraException if an error occurs on the LARA API side
     * @throws S3Exception   if an error occurs while uploading to S3
     */
    public Video uploadForTranscription(
            File file,
            String source,
            String target
    ) throws LaraException, S3Exception {
        return media.uploadForTranscription(file, file.getName(), source, target, null);
    }

    /**
     * Uploads a video file and creates a translated transcript request with advanced options.
     *
     * @param file    input video file
     * @param source  ISO language code of the source language; may be {@code null} for auto-detection
     * @param target  ISO language code of the target language
     * @param options transcript translation options; may be {@code null}
     * @return a {@link Video} object representing the created transcript request
     * @throws LaraException if an error occurs on the LARA API side
     * @throws S3Exception   if an error occurs while uploading to S3
     */
    public Video uploadForTranscription(
            File file,
            String source,
            String target,
            AudioTranscriptOptions options
    ) throws LaraException, S3Exception {
        return media.uploadForTranscription(file, file.getName(), source, target, options);
    }

    /**
     * Uploads a video file using an explicit filename and creates a translated transcript request.
     *
     * @param file     input video file
     * @param filename filename to send to the upload-url endpoint
     * @param source   ISO language code of the source language; may be {@code null} for auto-detection
     * @param target   ISO language code of the target language
     * @param options  transcript translation options; may be {@code null}
     * @return a {@link Video} object representing the created transcript request
     * @throws LaraException if an error occurs on the LARA API side
     * @throws S3Exception   if an error occurs while uploading to S3
     */
    public Video uploadForTranscription(
            File file,
            String filename,
            String source,
            String target,
            AudioTranscriptOptions options
    ) throws LaraException, S3Exception {
        return media.uploadForTranscription(file, filename, source, target, options);
    }

    /**
     * Retrieves the current status of a video transcript request.
     *
     * @param id identifier of the video resource returned during upload
     * @return the {@link Video} object updated with the current status
     * @throws LaraException if an error occurs on the LARA API side
     */
    public Video status(String id) throws LaraException {
        return media.status(id);
    }

    /**
     * Retrieves the translated transcript JSON for an already translated video job.
     *
     * @param id identifier of the video resource returned during upload
     * @return structured translated transcript result
     * @throws LaraException if an error occurs on the LARA API side
     */
    public MediaTextResult getTranslatedTranscript(String id) throws LaraException {
        return media.getTranslatedTranscript(id);
    }

    /**
     * Downloads the translated subtitles of a video job as a stream.
     *
     * @param id identifier of the video resource returned during upload
     * @return an {@link InputStream} from which the subtitle content can be read
     * @throws LaraException if an error occurs on the LARA API side
     * @throws S3Exception   if an error occurs while downloading from S3
     */
    public InputStream download(String id) throws LaraException, S3Exception {
        return media.download(id, null);
    }

    /**
     * Downloads the translated subtitles of a video job as a stream in the requested format.
     *
     * @param id      identifier of the video resource returned during upload
     * @param options download options (e.g. subtitle format); may be {@code null}
     * @return an {@link InputStream} from which the subtitle content can be read
     * @throws LaraException if an error occurs on the LARA API side
     * @throws S3Exception   if an error occurs while downloading from S3
     */
    public InputStream download(String id, SubtitleDownloadOptions options) throws LaraException, S3Exception {
        return media.download(id, options);
    }
}
