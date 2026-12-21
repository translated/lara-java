package com.translated.lara.translator;

/**
 * One translated transcript segment, shared by the audio and video transcript routes.
 * <p>
 * {@link AudioTextSegment} implements this interface.
 */
public interface MediaTextSegment {
    Integer getId();

    Double getStart();

    Double getEnd();

    String getText();

    String getTranslation();
}
