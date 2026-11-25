package org.example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
     * @return the grade for missing work
     */
    double missingWork(boolean firstMiss);
    /**
     * Rounds the score to two decimal places
     *
     * @param total must not be negative or out of the range of 0-100.0
     * @throws IllegalArgumentException if total is out of the range
     * @return returns the rounded score to 2 decimal places as a BigDecimal
     *
     */
    BigDecimal applyRounding(double total);
    /**
     * Apply the late penalty according to the calculation policy
     *
     * @param score must not be null
     * @param maxScore must not be less than or equal to 0
     * @throws NullPointerException if score is null
     * @throws IllegalArgumentException if maxScore is less than 0
     * @return returns the score with the late penalty
     */
    double applyLatePenalty(Score score, double maxScore);
    /**
     * Drops the lowest assessment if there is more than 1 assessment, if lowest is 100 nothing is dropped
     * @param assessments must not be null
     * @param scores must not be null
     * @throws NullPointerException if assessments or scores is null
     * @return returns the Optional.of(id) of the assessment dropped, Optional.empty() if there is nothing to be dropped or ineligible
     */
    Optional<String> dropLowestAssessment(Map<String, Score> scores, List<Assessment> assessments);
    /**
     * Prints out the grading policy
     */
    void viewGradingPolicy();
}
