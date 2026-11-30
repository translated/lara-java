package com.translated.lara.translator;

import java.util.List;

public class DocumentStyleguideSegment {
    private String contentType;
    private String sourceLanguage;
    private List<TextBlock> translation;
    private List<String> adaptedTo;
    private List<String> glossaries;
    private List<List<NGMemoryMatch>> adaptedToMatches;
    private List<List<NGGlossaryMatch>> glossariesMatches;
    private Results styleguideResults;
    private TextWarnings warnings;

    public String getContentType() {
        return contentType;
    }

    public String getSourceLanguage() {
        return sourceLanguage;
    }

    public List<TextBlock> getTranslation() {
        return translation;
    }

    public List<String> getAdaptedTo() {
        return adaptedTo;
    }

    public List<String> getGlossaries() {
        return glossaries;
    }

    public List<List<NGMemoryMatch>> getAdaptedToMatches() {
        return adaptedToMatches;
    }

    public List<List<NGGlossaryMatch>> getGlossariesMatches() {
        return glossariesMatches;
    }

    public Results getStyleguideResults() {
        return styleguideResults;
    }

    public TextWarnings getWarnings() {
        return warnings;
    }

    public static class Results {
        private List<TextBlock> originalTranslation;
        private List<StyleguideChange> changes;

        public List<TextBlock> getOriginalTranslation() {
            return originalTranslation;
        }

        public List<StyleguideChange> getChanges() {
            return changes;
        }
    }
}
