package com.translated.lara.translator;

import java.util.Map;

public class EvaluateSummary {
    public static class ConfidenceInterval {
        private double lower;
        private double upper;

        public double getLower() {
            return lower;
        }

        public double getUpper() {
            return upper;
        }
    }

    /** Verdict rates range from 0 to 1 and are null when no sources complete. */
    public static class Rates {
        private Double passRate;
        private Double failRate;
        private Double unknownRate;
        private Double marginOfError;
        private ConfidenceInterval confidenceInterval;

        public Double getMarginOfError() {
            return marginOfError;
        }

        public ConfidenceInterval getConfidenceInterval() {
            return confidenceInterval;
        }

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

    private String winner;
    private Double winnerConfidence;
    private int totalSources;
    private int completedSources;
    private Map<String, Rates> translations;

    public String getWinner() {
        return winner;
    }

    /** Z-score for the lead over the runner-up, when defined. */
    public Double getWinnerConfidence() {
        return winnerConfidence;
    }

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
