package com.translated.lara.translator;

/**
 * Represents a video transcript translation job handled by the LARA API.
 * <p>
 * Instances of this class are typically returned by {@link VideoTranslator}
 * when creating or querying a video transcript request. Video jobs share the
 * job lifecycle of audio jobs ({@link Audio.Status}) but carry only transcript
 * options, without audio-only voice settings.
 */
public class Video {

    private final String id;
    private final Audio.Status status;
    private final Double translatedSeconds;
    private final Double totalSeconds;
    private final String filename;
    private final String source;
    private final String target;
    private final AudioTranscriptOptions options;
    private final String errorReason;
    private final String createdAt;
    private final String updatedAt;

    /**
     * Creates a new {@code Video} instance.
     *
     * @param id                unique identifier of the video resource
     * @param status            current {@link Audio.Status} of the translation job
     * @param translatedSeconds number of seconds that have already been translated (may be fractional),
     *                          or {@code null} if not reported by the API
     * @param totalSeconds      total duration of the video in seconds (may be fractional),
     *                          or {@code null} if not reported by the API
     * @param filename          original file name of the uploaded video
     * @param source            ISO language code of the source language
     * @param target            ISO language code of the target language
     * @param options           transcript options used for the translation, if any
     * @param errorReason       error description returned by the API when {@code status == Audio.Status.ERROR}
     * @param createdAt         creation timestamp of the video resource
     * @param updatedAt         last update timestamp of the video resource
     */
    public Video(String id, Audio.Status status, Double translatedSeconds, Double totalSeconds, String filename,
                 String source, String target, AudioTranscriptOptions options, String errorReason,
                 String createdAt, String updatedAt) {
        this.id = id;
        this.status = status;
        this.translatedSeconds = translatedSeconds;
        this.totalSeconds = totalSeconds;
        this.filename = filename;
        this.source = source;
        this.target = target;
        this.options = options;
        this.errorReason = errorReason;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    /**
     * Returns the unique identifier of the video resource.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the current {@link Audio.Status} of the translation job.
     */
    public Audio.Status getStatus() {
        return status;
    }

    /**
     * Returns the number of seconds that have already been translated (may be fractional),
     * or {@code null} if not reported by the API.
     */
    public Double getTranslatedSeconds() {
        return translatedSeconds;
    }

    /**
     * Returns the total duration of the video in seconds (may be fractional),
     * or {@code null} if not reported by the API.
     */
    public Double getTotalSeconds() {
        return totalSeconds;
    }

    /**
     * Returns the original file name of the uploaded video.
     */
    public String getFilename() {
        return filename;
    }

    /**
     * Returns the ISO language code of the source language.
     */
    public String getSource() {
        return source;
    }

    /**
     * Returns the ISO language code of the target language.
     */
    public String getTarget() {
        return target;
    }

    /**
     * Returns the transcript options used for the translation, if any.
     */
    public AudioTranscriptOptions getOptions() {
        return options;
    }

    /**
     * Returns the error description when the job status is {@link Audio.Status#ERROR}.
     */
    public String getErrorReason() {
        return errorReason;
    }

    /**
     * Returns the creation timestamp of the video resource.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    /**
     * Returns the last update timestamp of the video resource.
     */
    public String getUpdatedAt() {
        return updatedAt;
    }
}
