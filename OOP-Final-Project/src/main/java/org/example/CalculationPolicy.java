package org.example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 This interface defines what methods are required in a CalculationPolicy
 */
public interface CalculationPolicy {
    /**
     * This method performs the calculations
     * @param scores must not be null
     * @param assessments must not be null
     * @throws NullPointerException if scores or assessments is null
     * @return a ResultReport with final grade, included/excluded assessments
     */
    ResultReport calculate(Map<String, Score> scores, List<Assessment> assessments);
    /**
     * Defines the rules for missing work
     *
     * @param firstMiss true or false to determine result
     * @throws NullPointerException if score is null
     * @return returns 50.0 if it's their first missed assessment otherwise return 0.0
     */
    double missingWork(boolean firstMiss);
    /**
     * Rounds the score to two decimal places
     *
     * @param score must not be null
     * @throws NullPointerException if score is null
     * @return returns the rounded score to 2 decimal places as a BigDecimal
     */
    BigDecimal applyRounding(Score score);
    /**
     * Apply the late penalty of 2% a day to the assessment if daysLate greater than 0, max of 10 days
     *
     * @param assessment must not be null
     * @param score must not be null
     * @throws NullPointerException if score or assessment is null
     * @throws IllegalArgumentException if daysLate is negative
     * @return returns the score with the late penalty
     */
    double applyLatePenalty(Assessment assessment, Score score);
    /**
     * Drops the lowest assessment if the learner has no missing assessments, if lowest is 100 nothing is dropped
     *
     * @param assessment must not be null
     * @param scores must not be null
     * @throws NullPointerException if assessment is null
     * @return returns the id of the assessment dropped, nothing if there is nothing to be dropped or ineligible
     */
    String dropLowestAssessment(Map<String, Score> scores, List<Assessment> assessment);
    /**
     * Prints out the grading policy
     */
    void viewGradingPolicy();
}
