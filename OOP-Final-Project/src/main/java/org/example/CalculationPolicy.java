package org.example;

import java.math.BigDecimal;
import java.util.List;

/**
 This interface defines what methods are required in a CalculationPolicy
 */
public interface CalculationPolicy {
    /**
     * Defines the rules for missing work
     *
     * @param score must not be null
     * @throws NullPointerException if score is null
     * @return returns 50.0 if it's their first missed assessment otherwise return 0.0
     */
    double missingWork(Score score);
    /**
     * Rounds the score to two decimal places
     *
     * @param score must not be null
     * @throws NullPointerException if score is null
     * @return returns the rounded score to 2 decimal places as a BigDecimal
     */
    BigDecimal applyRounding(Score score);
    /**
     * Apply the late penalty to the assessment if daysLate greater than 0 if daysLate greater than 7 days
     * the assessment is marked as missing
     *
     * @param assessment must not be null
     * @param score must not be null
     * @param daysLate must not be negative
     * @throws NullPointerException if score or assessment is null
     * @throws IllegalArgumentException if daysLate is negative
     * @return returns the score with the late penalty
     */
    double applyLatePenalty(Assessment assessment, Score score, int daysLate);
    /**
     * Drops the lowest assessment if the learner has no missing assessments
     *
     * @param assessment must not be null
     * @throws NullPointerException if assessment is null
     * @return returns true if successful, false if failure
     */
    boolean dropLowestAssessment(List<Assessment> assessment);
    /**
     * Prints out the grading policy
     */
    void viewGradingPolicy();
}
