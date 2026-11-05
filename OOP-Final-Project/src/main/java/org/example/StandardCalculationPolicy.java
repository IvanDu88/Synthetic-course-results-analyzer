package org.example;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * This class implements the CalculationPolicy and provides standard calculation policies
 */
public class StandardCalculationPolicy implements CalculationPolicy{

    /**
     * This method performs the calculations
     * @param scores must not be null
     * @param assessments must not be null
     * @throws NullPointerException if scores or assessments is null
     * @return a ResultReport with final grade, included/excluded assessments
     */
    public ResultReport calculate(Map<String, Score> scores, List<Assessment> assessments) {
        if(scores==null) {
            throw new NullPointerException("Scores cannot be null");
        }
        if(assessments==null) {
            throw new NullPointerException("Assessments cannot be null");
        }
        String droppedId = "";
        boolean firstMissed = false;
        double average = 0;
        Map<String, Score> includedAssessments = new HashMap<>();
        Map<String, Score> excludedAssessments = new HashMap<>();
        BigDecimal finalAverage = null;
        return new ResultReport(finalAverage, includedAssessments, excludedAssessments);
    }
    /**
     * Defines the rules for missing work
     *
     * @param firstMiss true or false to determine result
     * @return returns 50.0 if it's their first missed assessment otherwise return 0.0
     * @throws NullPointerException if score is null
     */
    @Override
    public double missingWork(boolean firstMiss) {
        return firstMiss ? 50.0: 0;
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
     * Apply the late penalty of 2% a day to the assessment if daysLate greater than 0, max of 10 days
     *
     *
     * @param assessment must not be null
     * @param score must not be null
     * @return returns the score with the late penalty
     * @throws NullPointerException if score or assessment is null
     * @throws IllegalArgumentException if daysLate is negative
     */
    @Override
    public double applyLatePenalty(Assessment assessment, Score score) {
        if(assessment==null)
            throw new NullPointerException("Assessment cannot be null");
        if(score==null)
            throw new NullPointerException("Score cannot be null");
        double penalty = score.getDaysLate()*2;
        if(penalty>20) {
            penalty=20;
        }
        if(penalty>score.getGrade()) {
            return 0.0;
        } else {
            return score.getGrade()-penalty;
        }
    }

    /**
     * Drops the lowest assessment if the learner has no missing assessments, if lowest is 100 nothing is dropped
     *
     *
     * @param assessment must not be null
     * @param scores must not be null
     * @return returns the id of the assessment dropped, nothing if there is nothing to be dropped or ineligible
     * @throws NullPointerException if assessment is null
     */
    @Override
    public String dropLowestAssessment(Map<String, Score> scores, List<Assessment> assessment) {
        String id = "";
        double lowest = 100.0;
        return "";
    }

    /**
     * Prints out the grading policy
     */
    @Override
    public void viewGradingPolicy() {

    }
}
