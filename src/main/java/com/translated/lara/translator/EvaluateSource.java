package com.translated.lara.translator;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.Objects;

public class EvaluateSource {
    public static class Model {
        private final String translation;

        public Model(String translation) {
            this.translation = translation;
        }

        public String getTranslation() {
            return translation;
        }
    }

    private final String source;
    private final String sourceLanguage;
    private final String targetLanguage;
    @SerializedName(value = "translations", alternate = {"models"})
    private final Map<String, Model> translations;
    private String[] adaptTo;
    private String[] glossaries;
    private String styleguideId;
    private String[] contextDescription;

    /** Supply one to four translations keyed by their exact model names. */
    public EvaluateSource(String source, String sourceLanguage, String targetLanguage, Map<String, Model> translations) {
        this.source = source;
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.translations = Objects.requireNonNull(translations, "translations");
    }

    public String getSource() {
        return source;
    }

    public String getSourceLanguage() {
        return sourceLanguage;
    }

    public String getTargetLanguage() {
        return targetLanguage;
    }

    public Map<String, Model> getTranslations() {
        return translations;
    }

    /** @deprecated Use {@link #getTranslations()}. */
    @Deprecated
    public Map<String, Model> getModels() {
        return getTranslations();
    }

    public String[] getAdaptTo() {
        return adaptTo;
    }

    /** Omit to select accessible memories, or pass an empty array to disable memory matches. */
    public EvaluateSource setAdaptTo(String... adaptTo) {
        this.adaptTo = adaptTo;
        return this;
    }

    public String[] getGlossaries() {
        return glossaries;
    }

    public EvaluateSource setGlossaries(String... glossaries) {
        this.glossaries = glossaries;
        return this;
    }

    public String getStyleguideId() {
        return styleguideId;
    }

    public EvaluateSource setStyleguideId(String styleguideId) {
        this.styleguideId = styleguideId;
        return this;
    }

    public String[] getContextDescription() {
        return contextDescription;
    }

    public EvaluateSource setContextDescription(String... contextDescription) {
        this.contextDescription = contextDescription;
        return this;
    }
}
