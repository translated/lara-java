package com.translated.lara.translator;

import java.util.List;

/**
 * Structured translated transcript, shared by the audio and video transcript routes.
 * <p>
 * {@link AudioTextResult} implements this interface.
 */
public interface MediaTextResult {
    String getId();

    String getSource();

    String getTarget();

    String getFilename();

    Double getDuration();

    String getText();

    String getTranslation();

    List<? extends MediaTextSegment> getSegments();
}
