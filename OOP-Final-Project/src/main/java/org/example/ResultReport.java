package org.example;

import java.math.BigDecimal;
import java.util.Map;

/**
 * This class handles the reports, with the final grade, and what assessments are included/excluded from the final grade
 */
public class ResultReport implements ReportFormatter{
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

        if (includedAssessments == null || excludedAssessments == null) {
            throw new NullPointerException("Assessment maps cannot be null");
        }

        if (finalTotal.compareTo(BigDecimal.ZERO) < 0 || finalTotal.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Final total must be between 0 and 100");
        }

        this.finalTotal = finalTotal;
        this.includedAssessments = Map.copyOf(includedAssessments);
        this.excludedAssessments = Map.copyOf(excludedAssessments);
    }
    /**
     * Returns the final grade.
     * @return final grade
     */
    public BigDecimal getFinalTotal() {
        return finalTotal;
    }

    /**
     * Returns the assessments included in the final calculation.
     * @return immutable map of included assessments
     */
    public Map<String, Score> getIncludedAssessments() {
        return includedAssessments;
    }

    /**
     * Returns the assessments excluded from the final calculation.
     * @return immutable map of excluded assessments
     */
    public Map<String, Score> getExcludedAssessments() {
        return excludedAssessments;
    }

    /**
     * Formats the report into a readable String.
     * @return formatted learner report
     */
    @Override
    public String formatReport() {

        StringBuilder report = new StringBuilder();

        report.append("----- Learner Grade Report -----\n");
        report.append(String.format("Final Grade: %.2f%%\n", finalTotal));

        report.append("\nIncluded Assessments:\n");

        for (String id : includedAssessments.keySet()) {
            Score score = includedAssessments.get(id);

            report.append(id).append(": ").append(score.getGrade()).append("%\n");
        }

        report.append("\nExcluded Assessments:\n");

        for (String id : excludedAssessments.keySet()) {
            Score score = excludedAssessments.get(id);

            report.append(id).append(": ").append(score.getGrade()).append("%\n");
        }

        return report.toString();
    }
    /**
     * Prints the formatted report to the console.
     */
    public void printReport() {
        System.out.println(formatReport());
    }

}
