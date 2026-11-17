package org.example;

import java.math.BigDecimal;
import java.util.Map;

public class ResultReport {
    private final BigDecimal finalTotal;
    private final Map<String, Score> includedAssessments;
    private final Map<String, Score> excludedAssessments;

    /**
     * Constructor for ResultReport
     * @param finalTotal not negative or greater than 100.0
     * @param includedAssessments must not be null
     * @param excludedAssessments must not be null
     * @throws IllegalArgumentException if finalTotal is out of bounds
     * @throws NullPointerException if includedAssessments/excludedAssessments is null
     */
    public ResultReport(BigDecimal finalTotal, Map<String, Score> includedAssessments, Map<String, Score> excludedAssessments) {
        
        if(finalTotal == null) {
            throw new NullPointerException("Final total cannot be null");
        }
        if(finalTotal.compareTo(BigDecimal.ZERO) < 0 || finalTotal.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Final total must be between 0 and 100");
        }
        if(includedAssessments == null) {
            throw new NullPointerException("Included assessments cannot be null");
        }
        if(excludedAssessments == null) {
            throw new NullPointerException("Excluded assessments cannot be null");
        }
        this.finalTotal = finalTotal;
        this.includedAssessments = Map.copyOf(includedAssessments);
        this.excludedAssessments = Map.copyOf(excludedAssessments);
    }

    public BigDecimal getFinalTotal() {
        return finalTotal;
    }

    public Map<String, Score> getIncludedAssessments() {
        return includedAssessments;
    }

    public Map<String, Score> getExcludedAssessments() {
        return excludedAssessments;
    }

}

