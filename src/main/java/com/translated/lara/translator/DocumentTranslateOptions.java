package com.translated.lara.translator;

import com.translated.lara.net.HttpParams;

import java.util.List;

public class DocumentTranslateOptions {

    private String[] adaptTo = null;
    private String[] glossaries = null;
    private String outputFormat = null;
    private Boolean noTrace = null;
    private String styleguideId;
    private String styleguideExplanationLanguage;
    private TranslationStyle style = null;
    private String password = null;
    private DocumentExtractionParams extractionParams = null;
    private Boolean reasoning = null;
    private ReasoningEffort reasoningEffort = null;

    public String[] getAdaptTo() {
        return adaptTo;
    }

    public DocumentTranslateOptions setAdaptTo(List<String> adaptTo) {
        this.adaptTo = adaptTo != null ? adaptTo.toArray(new String[0]) : null;
        return this;
    }

    public DocumentTranslateOptions setAdaptTo(String... adaptTo) {
        this.adaptTo = adaptTo;
        return this;
    }

    public String getOutputFormat() {
        return outputFormat;
    }

    public DocumentTranslateOptions setOutputFormat(String outputFormat) {
        this.outputFormat = outputFormat;
        return this;
    }

    public String[] getGlossaries() {
        return glossaries;
    }

    public DocumentTranslateOptions setGlossaries(List<String> glossaries) {
        this.glossaries = glossaries != null ? glossaries.toArray(new String[0]) : null;
        return this;
    }

    public DocumentTranslateOptions setGlossaries(String... glossaries) {
        this.glossaries = glossaries;
        return this;
    }

    public Boolean getNoTrace() {
        return noTrace;
    }

    public DocumentTranslateOptions setNoTrace(Boolean noTrace) {
        this.noTrace = noTrace;
        return this;
    }

    public String getStyleguideId() {
        return styleguideId;
    }

    public DocumentTranslateOptions setStyleguideId(String styleguideId) {
        this.styleguideId = styleguideId;
        return this;
    }

    public String getStyleguideExplanationLanguage() {
        return styleguideExplanationLanguage;
    }

    public DocumentTranslateOptions setStyleguideExplanationLanguage(String styleguideExplanationLanguage) {
        this.styleguideExplanationLanguage = styleguideExplanationLanguage;
        return this;
    }

    public TranslationStyle getStyle() {
        return style;
    }

    public DocumentTranslateOptions setStyle(TranslationStyle style) {
        this.style = style;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public DocumentTranslateOptions setPassword(String password) {
        this.password = password;
        return this;
    }

    public DocumentExtractionParams getExtractionParams() {
        return extractionParams;
    }

    public DocumentTranslateOptions setExtractionParams(DocumentExtractionParams extractionParams) {
        this.extractionParams = extractionParams;
        return this;
    }

    public Boolean getReasoning() {
        return reasoning;
    }

    public DocumentTranslateOptions setReasoning(Boolean reasoning) {
        this.reasoning = reasoning;
        return this;
    }

    public ReasoningEffort getReasoningEffort() {
        return reasoningEffort;
    }

    /** Requires reasoning set to {@code true}; {@code null} uses the server default. */
    public DocumentTranslateOptions setReasoningEffort(ReasoningEffort reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public HttpParams<Object> toParams() {
        HttpParams<Object> params = new HttpParams<>();
        params.set("adapt_to", adaptTo);
        params.set("glossaries", glossaries);
        params.set("output_format", outputFormat);
        params.set("styleguide_id", styleguideId);
        params.set("styleguide_explanation_language", styleguideExplanationLanguage);
        params.set("style", TranslationStyle.toString(style));
        params.set("password", password);
        params.set("reasoning", reasoning);
        params.set("reasoning_effort", ReasoningEffort.toString(reasoningEffort));

        return params;
    }
}
