package com.translated.lara.translator;

import java.util.Map;

public class EvaluateSummary {
    /** Verdict rates range from 0 to 1 and are null when no sources complete. */
    public static class Rates {
        private Double passRate;
        private Double failRate;
        private Double unknownRate;

        public Double getPassRate() {
            return passRate;
        }

        public Double getFailRate() {
            return failRate;
        }

        public Double getUnknownRate() {
            return unknownRate;
        }
    }

    private int totalSources;
    private int completedSources;
    private Map<String, Rates> translations;

    public int getTotalSources() {
        return totalSources;
    }

    public int getCompletedSources() {
        return completedSources;
    }

    public Map<String, Rates> getTranslations() {
        return translations;
    }
}
