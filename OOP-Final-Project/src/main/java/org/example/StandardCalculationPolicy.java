package org.example;

import java.math.BigDecimal;
import java.util.List;

/**
 * This class implements the CalculationPolicy and provides standard calculation policies
 */
public class StandardCalculationPolicy implements CalculationPolicy{

    /**
     * Defines the rules for missing work
     *
     * @param score must not be null
     * @return returns 50.0 if it's their first missed assessment otherwise return 0.0
     * @throws NullPointerException if score is null
     */
    @Override
    public double missingWork(Score score) {
        return 0;
    }

    /**
     * Rounds the score to two decimal places
     *
     * @param score must not be null
     * @return returns the rounded score to 2 decimal places as a BigDecimal
     * @throws NullPointerException if score is null
     */
    @Override
    public BigDecimal applyRounding(Score score) {
        return null;
    }

    /**
     * Apply the late penalty to the assessment if daysLate greater than 0 if daysLate greater than 7 days
     * the assessment is marked as missing
     *
     * @param assessment must not be null
     * @param score must not be null
     * @param daysLate must not be negative
     * @return returns the score with the late penalty
     * @throws NullPointerException if score or assessment is null
     * @throws IllegalArgumentException if daysLate is negative
     */
    @Override
    public double applyLatePenalty(Assessment assessment, Score score, int daysLate) {
        return 0;
    }

    /**
     * Drops the lowest assessment if the learner has no missing assessments
     *
     * @param assessment must not be null
     * @return returns true if successful, false if failure
     * @throws NullPointerException if assessment is null
     */
    @Override
    public boolean dropLowestAssessment(List<Assessment> assessment) {
        return false;
    }

    /**
     * Prints out the grading policy
     */
    @Override
    public void viewGradingPolicy() {

    }
}
