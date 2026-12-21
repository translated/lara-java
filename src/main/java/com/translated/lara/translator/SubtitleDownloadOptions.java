package com.translated.lara.translator;

import com.translated.lara.net.HttpParams;

/**
 * Options for downloading the result of an audio or video job.
 */
public class SubtitleDownloadOptions {

    private SubtitleFormat outputFormat = null;

    public SubtitleFormat getOutputFormat() {
        return outputFormat;
    }

    /**
     * Sets the subtitle format for a transcript job. Leave it unset to download the dubbed audio,
     * or the default SRT for transcripts.
     *
     * @param outputFormat subtitle format; may be {@code null}
     * @return this options instance
     */
    public SubtitleDownloadOptions setOutputFormat(SubtitleFormat outputFormat) {
        this.outputFormat = outputFormat;
        return this;
    }

    public HttpParams<Object> toParams() {
        HttpParams<Object> params = new HttpParams<>();
        params.set("output_format", SubtitleFormat.toString(outputFormat));

        return params;
    }
}
