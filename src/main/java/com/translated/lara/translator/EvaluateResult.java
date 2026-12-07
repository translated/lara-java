package com.translated.lara.translator;

import java.util.Map;

public class EvaluateResult {
    public enum Verdict { PASS, FAIL, UNKNOWN }

    public static class Model {
        private String translation;
        private Verdict verdict;

        public String getTranslation() {
            return translation;
        }

        public Verdict getVerdict() {
            return verdict;
        }
    }

    private String id;
    private String source;
    private String sourceLanguage;
    private String targetLanguage;
    private String status;
    private Map<String, Model> translations;
    private String explanation;

    public String getId() {
        return id;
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

    public String getStatus() {
        return status;
    }

    public Map<String, Model> getTranslations() {
        return translations;
    }

    public String getExplanation() {
        return explanation;
    }
}
