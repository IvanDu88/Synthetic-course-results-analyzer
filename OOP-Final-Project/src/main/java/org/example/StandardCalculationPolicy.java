package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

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
        //Variables and Collections to store information for loops and return values
        boolean firstMissed = true;
        double average = 0;
        double totalWeight = 0;
        double currentGrade = 0;
        Map<String, Score> includedAssessments = new HashMap<>();
        Map<String, Score> excludedAssessments = new HashMap<>();
        List<Assessment> copyOfAssessments = new ArrayList<>(assessments);
        //Loop through all keys and find the matching assessment
        for(Assessment a: assessments) {
            for(String key: scores.keySet()) {
                if(a.getId().equals(key)) {
                    //Get the score
                    Score s = scores.get(key);
                    currentGrade=s.getGrade();
                    //If the assessment is marked as missing, then check if it's the first offense
                    if(s.isMissing()) {
                        currentGrade=(missingWork(firstMissed)/100)*a.getMaxScore();
                        if(firstMissed) {
                            firstMissed=false;
                        }
                    }
                    //If it's late deduct the late penalty and add it to the current grade
                    else if(s.getDaysLate()>0)  {
                        currentGrade=applyLatePenalty(s, a.getMaxScore());
                    }
                    //Create a new score with the actual grade after penalties
                    Score newScore = new Score(currentGrade, s.getDaysLate(), s.isMissing());
                    //Add it to the included assessments map
                    includedAssessments.put(key, newScore);
                    //Remove this assessment from the copy so that all remaining assessments are marked as missing
                    copyOfAssessments.remove(a);
                }
            }
        }
        //Mark all remaining assessments with no score as missing
        for(Assessment a: copyOfAssessments) {
            Score newScore = new Score((missingWork(firstMissed)/100)*a.getMaxScore(), 0, true);
            firstMissed=false;
            includedAssessments.put(a.getId(), newScore);
        }
        Optional<String> droppedId = Optional.empty();
        if(firstMissed&&assessments.size()>1) {
            droppedId = dropLowestAssessment(includedAssessments, assessments);
        }
        //If there is an assessment to be dropped then move it from the included map to the excluded map
        if(droppedId.isPresent()) {
            String key = droppedId.get();
            Score s = includedAssessments.get(key);
            includedAssessments.remove(key);
            excludedAssessments.put(key, s);
        }
        //Calculate total weight
        for(String key: includedAssessments.keySet()) {
            for(Assessment a: assessments) {
                if(a.getId().equals(key)) {
                    totalWeight+=a.getWeight();
                }
            }
        }
        //Calculate average
        for(String key: includedAssessments.keySet()) {
            for(Assessment a: assessments) {
                if(a.getId().equals(key)) {
                    double percent = (includedAssessments.get(key).getGrade()/a.getMaxScore())*100;
                    average+=percent*(a.getWeight()/totalWeight);
                }
            }
        }
        //Round the average to two decimal points
        BigDecimal finalAverage = applyRounding(average);
        //Cap grade at 100%
        if (finalAverage.compareTo(BigDecimal.valueOf(100))>0) {
            finalAverage=BigDecimal.valueOf(100.0);
        }
        //Return
        return new ResultReport(finalAverage, includedAssessments, excludedAssessments);
    }
    /**
     * Defines the rules for missing work
     *
     * @param firstMiss true or false to determine result
     * @return returns 50.0 if it's their first missed assessment otherwise return 0.0
     */
    @Override
    public double missingWork(boolean firstMiss) {
        return firstMiss ? 50.0: 0;
    }

    /**
     * Rounds the score to two decimal places
     *
     * @param total must not be negative or out of the range of 0-100.0
     * @throws IllegalArgumentException if total is out of the range
     * @return returns the rounded score to 2 decimal places as a BigDecimal
     *
     */
    @Override
    public BigDecimal applyRounding(double total) {
        if(!Double.isFinite(total)||total<0||total>100) {
            throw new IllegalArgumentException("Total grade cannot be less than 0 or greater than 100");
        }
        //Round the total to two decimal places
        BigDecimal roundedTotal = BigDecimal.valueOf(total);
        return roundedTotal.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Apply the late penalty of 2% a day to the assessment if daysLate greater than 0, max of 10 days
     *
     * @param score must not be null
     * @param maxScore must not be less than or equal to 0
     * @throws NullPointerException if score is null
     * @throws IllegalArgumentException if maxScore is less than 0
     * @return returns the score with the late penalty
     */
    @Override
    public double applyLatePenalty(Score score, double maxScore) {
        if(score==null)
            throw new NullPointerException("Score cannot be null");
        if(!Double.isFinite(maxScore)||maxScore<=0) {
            throw new IllegalArgumentException("Max Score cannot be less than 0");
        }
        //Calculate penalty
        double penalty = score.getDaysLate()*2;
        //If its more than 10 days late, then set the penalty to 20
        if(penalty>20) {
            penalty=20;
        }
        double percent = (score.getGrade()/maxScore) * 100;
        //Return the result of the deduction
        return (Math.max(0, percent-penalty)/100)*maxScore;
    }

    /**
     * Drops the lowest assessment if the learner has no missing assessments and there is more than 1 assessment,
     * if lowest is 100 nothing is dropped
     *
     * @param assessments must not be null
     * @param scores must not be null
     * @throws NullPointerException if assessments or scores is null
     * @return returns the Optional.of(id) of the assessment dropped, Optional.empty() if there is nothing to be dropped or ineligible
     */
    @Override
    public Optional<String> dropLowestAssessment(Map<String, Score> scores, List<Assessment> assessments) {
        if(assessments==null) {
            throw new NullPointerException("Assessments cannot be null");
        }
        if(scores==null) {
            throw new NullPointerException("Scores cannot be null");
        }
        if(assessments.size()<=1) {
            return Optional.empty();
        }
        //Start lowest at 100 and a blank id, 100 because contract says if its 100 nothing is dropped
        String id = "";
        double lowest = 100.0;
        for(String key: scores.keySet()) {
            for(Assessment assess: assessments) {
                if(assess.getId().equals(key)) {
                    double percent = (scores.get(key).getGrade()/assess.getMaxScore()*100);
                    if(lowest>percent) {
                        lowest = percent;
                        id=key;
                    }
                }
            }
        }
        if(id.isBlank())
            return Optional.empty();
        return Optional.of(id);
    }

    /**
     * Prints out the grading policy
     */
    @Override
    public void viewGradingPolicy() {
        System.out.println("\t-----Standard Grading Policy-----\n" +
                "First missed assessment is marked as a 50% any additionally missed assessments are marked as a 0%\n" +
                "Late penalties are 2% reduction per day with a maximum of 20% deduction\n" +
                "Final grades are rounded to 2 decimal places\n" +
                "The lowest assessment is dropped from the final grade if the learner has no missing assessments and there is more " +
                "than one assessment total\n");
    }
}
