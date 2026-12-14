package com.translated.lara.translator;

import java.util.List;

public class DocumentOptions {
    private String[] adaptTo = null;
    private String styleguideId;
    private String styleguideExplanationLanguage;
    private TranslationStyle style = null;
    private Boolean reasoning = null;
    private ReasoningEffort reasoningEffort = null;

    public String[] getAdaptTo() {
        return adaptTo;
    }

    public DocumentOptions setAdaptTo(List<String> adaptTo) {
        this.adaptTo = adaptTo != null ? adaptTo.toArray(new String[0]) : null;
        return this;
    }

    public DocumentOptions setAdaptTo(String... adaptTo) {
        this.adaptTo = adaptTo;
        return this;
    }

    public String getStyleguideId() {
        return styleguideId;
    }

    public DocumentOptions setStyleguideId(String styleguideId) {
        this.styleguideId = styleguideId;
        return this;
    }

    public String getStyleguideExplanationLanguage() {
        return styleguideExplanationLanguage;
    }

    public DocumentOptions setStyleguideExplanationLanguage(String styleguideExplanationLanguage) {
        this.styleguideExplanationLanguage = styleguideExplanationLanguage;
        return this;
    }

    public TranslationStyle getStyle() {
        return style;
    }

    public DocumentOptions setStyle(TranslationStyle style) {
        this.style = style;
        return this;
    }

    public Boolean getReasoning() {
        return reasoning;
    }

    public DocumentOptions setReasoning(Boolean reasoning) {
        this.reasoning = reasoning;
        return this;
    }

    public ReasoningEffort getReasoningEffort() {
        return reasoningEffort;
    }

    /** Requires reasoning set to {@code true}; {@code null} uses the server default. */
    public DocumentOptions setReasoningEffort(ReasoningEffort reasoningEffort) {
        this.reasoningEffort = reasoningEffort;
        return this;
    }
}
