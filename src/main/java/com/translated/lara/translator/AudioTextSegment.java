package com.translated.lara.translator;

/**
 * One translated transcript segment with source and translated text timings.
 */
public class AudioTextSegment implements MediaTextSegment {
    private Integer id;
    private Double start;
    private Double end;
    private String text;
    private String translation;

    public AudioTextSegment() {
    }

    public AudioTextSegment(Integer id, Double start, Double end, String text, String translation) {
        this.id = id;
        this.start = start;
        this.end = end;
        this.text = text;
        this.translation = translation;
    }

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public Double getStart() {
        return start;
    }

    @Override
    public Double getEnd() {
        return end;
    }

    @Override
    public String getText() {
        return text;
    }

    @Override
    public String getTranslation() {
        return translation;
    }
}
