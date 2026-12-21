package com.translated.lara.translator;

/**
 * Subtitle format for downloading the result of an audio or video transcript job.
 */
public enum SubtitleFormat {

    SRT("srt"),
    VTT("vtt");

    private final String value;

    SubtitleFormat(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }

    /**
     * Returns the API string value for the given format, or null if null.
     */
    public static String toString(SubtitleFormat format) {
        return format != null ? format.toString() : null;
    }
}
