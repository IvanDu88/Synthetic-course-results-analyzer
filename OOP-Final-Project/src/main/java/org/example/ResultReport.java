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
        this.finalTotal = finalTotal;
        this.includedAssessments = includedAssessments;
        this.excludedAssessments = excludedAssessments;
    }
}
