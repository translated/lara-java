package com.translated.lara.translator;

import com.translated.lara.net.HttpParams;

import java.util.List;

public class DocumentUploadOptions {

    private String[] adaptTo = null;
    private String[] glossaries = null;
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

    public DocumentUploadOptions setAdaptTo(List<String> adaptTo) {
        this.adaptTo = adaptTo != null ? adaptTo.toArray(new String[0]) : null;
        return this;
    }

    public DocumentUploadOptions setAdaptTo(String... adaptTo) {
        this.adaptTo = adaptTo;
        return this;
    }

    public String[] getGlossaries() {
        return glossaries;
    }

    public DocumentUploadOptions setGlossaries(List<String> glossaries) {
        this.glossaries = glossaries != null ? glossaries.toArray(new String[0]) : null;
        return this;
    }

    public DocumentUploadOptions setGlossaries(String... glossaries) {
        this.glossaries = glossaries;
        return this;
    }

    public Boolean getNoTrace() {
        return noTrace;
    }

    public DocumentUploadOptions setNoTrace(Boolean noTrace) {
        this.noTrace = noTrace;
        return this;
    }

    public String getStyleguideId() {
        return styleguideId;
    }

    public DocumentUploadOptions setStyleguideId(String styleguideId) {
        this.styleguideId = styleguideId;
        return this;
    }

    public String getStyleguideExplanationLanguage() {
        return styleguideExplanationLanguage;
    }

    public DocumentUploadOptions setStyleguideExplanationLanguage(String styleguideExplanationLanguage) {
        this.styleguideExplanationLanguage = styleguideExplanationLanguage;
        return this;
    }

    public TranslationStyle getStyle() {
        return style;
    }

    public DocumentUploadOptions setStyle(TranslationStyle style) {
        this.style = style;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public DocumentUploadOptions setPassword(String password) {
        this.password = password;
        return this;
    }

    public DocumentExtractionParams getExtractionParams() {
        return extractionParams;
    }

    public DocumentUploadOptions setExtractionParams(DocumentExtractionParams extractionParams) {
        this.extractionParams = extractionParams;
        return this;
    }

    public Boolean getReasoning() {
        return reasoning;
    }

    public DocumentUploadOptions setReasoning(Boolean reasoning) {
        this.reasoning = reasoning;
        return this;
    }

    public ReasoningEffort getReasoningEffort() {
        return reasoningEffort;
    }

    /** Requires reasoning set to {@code true}; {@code null} uses the server default. */
    public DocumentUploadOptions setReasoningEffort(ReasoningEffort reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }

    public HttpParams<Object> toParams() {
        HttpParams<Object> params = new HttpParams<>();
        params.set("adapt_to", adaptTo);
        params.set("glossaries", glossaries);
        params.set("styleguide_id", styleguideId);
        params.set("styleguide_explanation_language", styleguideExplanationLanguage);
        params.set("style", TranslationStyle.toString(style));
        params.set("password", password);
        params.set("extraction_params", extractionParams != null ? extractionParams.toParams() : null);
        params.set("reasoning", reasoning);
        params.set("reasoning_effort", ReasoningEffort.toString(reasoningEffort));

        return params;
    }
}
