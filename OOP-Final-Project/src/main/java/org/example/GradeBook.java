package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 This class stores all the information about each individual learner and assessment
 */
public class GradeBook {
    private Map<String, Assessment> assessments;
    private Map<String, LearnerRecord> learners;
    private CalculationPolicy calculationPolicy;

    /**
     * Constructor to initialize a grade book
     * @param calculationPolicy must not be null
     */
    public GradeBook(CalculationPolicy calculationPolicy) {
        if(calculationPolicy==null) {
            throw new NullPointerException("CalculationPolicy cannot be null");
        }
        this.assessments = new HashMap<>();
        this.learners = new HashMap<>();
        this.calculationPolicy = calculationPolicy;
    }

    /**
     * Returns an immutable snapshot of all assessments
     * @return immutable list of assessments
     */
    public List<Assessment> getAssessments() {
        return List.copyOf(assessments.values());
    }

    /**
     This method will return an immutable snapshot of all the learners
     @return an immutable shallow copy of a list of all learners in the grade book
     */
    public List<LearnerRecord> getLearners() {
        return List.copyOf(learners.values());
    }

    /**
     * Adds an assessment to the grade book.
     * @param a must not be null
     * @throws NullPointerException if assessment is null
     * @throws IllegalArgumentException if total assessment weight exceeds 100
     * @return true if successfully added, false if ID already exists
     */
    public boolean addAssessment(Assessment a) {
        if (a == null) {
            throw new NullPointerException("Assessment cannot be null");
        }

        if (assessments.containsKey(a.getId())) {
            return false;
        }

        double totalWeight = a.getWeight();

        for (Assessment existing : assessments.values()) {
            totalWeight += existing.getWeight();
        }

        if (totalWeight > 100) {
            throw new IllegalArgumentException("Total assessment weight cannot exceed 100");
        }

        assessments.put(a.getId(), a);

        return true;
    }

    /**
     * This method will add a new learner to the grade book if the learner is not already in the grade book
     * @param learner must not be null
     * @throws NullPointerException if learner is null
     * @return true for successful add, false for unsuccessful add
     */
    public boolean addLearner(LearnerRecord learner) {
        //If learner is null throw exception
        if(learner==null) {
            throw new NullPointerException("Learner cannot be null");
        }

        String learnerIdentifier = learner.getId().strip().toLowerCase(Locale.ROOT);

        //If the id is already present in the learners map then return false
        if(learners.containsKey(learnerIdentifier)) {
            return false;
        }

        //Otherwise add the learner to the map and return true
        learners.put(learnerIdentifier, learner);
        return true;
    }

    /**
     * Add a new grade for a learners assessment, learnerId and assessmentId is normalized by stripping leading and trailing spaces
     * and also lowercased using Locale.ROOT before use.
     *
     * @param learnerId must not be null or blank
     * @param assessmentId must not be null or blank
     * @param score must not be null
     * @throws NullPointerException if learnerId/assessmentId/score is null
     * @throws IllegalArgumentException if learnerId/assessmentId is blank or score>maxScore
     * @return true for successful add, false for unsuccessful add
     */
    public boolean addNewGrade(String learnerId, String assessmentId, Score score) {
        if(learnerId==null) {
            throw new NullPointerException("Learner ID must not be null");
        }
        if(assessmentId==null) {
            throw new NullPointerException("Assessment ID must not be null");
        }
        if(score==null) {
            throw new NullPointerException("Score must not be null");
        }
        if(learnerId.isBlank()) {
            throw new IllegalArgumentException("Learner ID must not be blank");
        }
        if(assessmentId.isBlank()) {
            throw new IllegalArgumentException("Assessment ID must not be blank");
        }

        //Normalize
        String learnerIdentifier = learnerId.strip().toLowerCase(Locale.ROOT);
        String assessmentIdentifier = assessmentId.strip().toLowerCase(Locale.ROOT);

        if(assessments.containsKey(assessmentIdentifier)&&assessments.get(assessmentIdentifier).getMaxScore()<score.getGrade()) {
            throw new IllegalArgumentException("Score cannot be greater than max score");
        }

        //Make sure that the learner and the assessment exist
        if(learners.containsKey(learnerIdentifier)&&assessments.containsKey(assessmentIdentifier)) {
            //Call addNewGrade in the LearnerRecord class to add it to the individual learners grade map and return if it was
            //Successful or not
            return learners.get(learnerIdentifier).addNewGrade(assessments.get(assessmentIdentifier), score);
        } else {
            return false;
        }
    }

    /**
     * Removes an assessment if it exists and has not been graded
     * @param id must not be null or blank
     * @throws NullPointerException if ID is null
     * @throws IllegalArgumentException if ID is blank
     * @return true if removed, false if it does not exist or has been graded
     */
    public boolean removeAssessment(String id) {
        if (id == null) {
            throw new NullPointerException("ID cannot be null");
        }

        if (id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }

        String identifier = id.strip().toLowerCase(Locale.ROOT);

        if (!assessments.containsKey(identifier)) {
            return false;
        }
        // Check if any learner already has a grade for this assessment
        for (LearnerRecord learner : learners.values()) {
            if (learner.getGrades().containsKey(identifier)) {
                return false;
            }
        }

        assessments.remove(identifier);
        return true;
    }

    /**
     * This method will remove a learner from the grade book if their id exists
     * @param id is not null, id will be normalized with removing leading and trailing spaces and lower cased using Locale.ROOT
     * @throws NullPointerException if id is null
     * @throws IllegalArgumentException if id is blank
     * @return true if successful removal, false if unsuccessful removal
     */
    public boolean removeLearner(String id) {
        if(id==null) {
            throw new NullPointerException("ID cannot be null");
        }
        if(id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        //Normalize id
        String learnerIdentifier = id.strip().toLowerCase(Locale.ROOT);
        //Make sure the learner exists
        if(learners.containsKey(learnerIdentifier)) {
            learners.remove(learnerIdentifier);
            return true;
        }
        return false;
    }


    //This method is used for students who want to see what their final projected grade would be
    //if they got a certain grade on a certain assignment
    /**
     * @param learnerId must identify an existing learner
     * @param assessmentId must identify an existing assessment
     * @param possibleGrades must contain grades between 0 and 100
     * @throws NullPointerException if any parameter is null
     * @throws IllegalArgumentException if IDs are invalid or grades
     * are outside the allowed range
     * @return list of projected final grades
     */
    public List<Double> projectFinalGrade(String learnerId, String assessmentId, List<Double> possibleGrades) {

        if (learnerId == null || assessmentId == null ||possibleGrades == null) {
            throw new NullPointerException("Parameters cannot be null");
        }

        if (learnerId.isBlank() || assessmentId.isBlank()) {
            throw new IllegalArgumentException("IDs cannot be blank");
        }

        String learnerIdentifier = learnerId.strip().toLowerCase(Locale.ROOT);

        String assessmentIdentifier = assessmentId.strip().toLowerCase(Locale.ROOT);

        if (!learners.containsKey(learnerIdentifier) || !assessments.containsKey(assessmentIdentifier)) {
            throw new IllegalArgumentException("Learner or assessment does not exist");
        }

        LearnerRecord learner = learners.get(learnerIdentifier);

        List<Double> projections = new ArrayList<>();

        for (Double grade : possibleGrades) {

            if (grade == null) {
                throw new NullPointerException("Grade cannot be null");
            }

            if (!Double.isFinite(grade) || grade < 0 || grade > 100) {
                throw new IllegalArgumentException("Grade must be between 0 and 100");
            }

            Map<String, Score> projectedScores = new HashMap<>(learner.getGrades());

            projectedScores.put(assessmentIdentifier, new Score(grade, 0, false));

            ResultReport report = calculationPolicy.calculate(projectedScores, getAssessments());

            projections.add(report.getFinalTotal().doubleValue());
        }

        return List.copyOf(projections);
    }

    /**
     * This method will delegate to other methods to calculate and print out the specific learners report
     * @param learnerId must be a valid id, it is normalized before use by stripping leading and trailing whitespace and lower cased using
     * Locale.ROOT and must not be null or blank
     * @throws NullPointerException if learnerId is null
     * @throws IllegalArgumentException if learnerId is blank or learner does not exist
     */

    public void generateReport(String learnerId) {
        if(learnerId==null) {
            throw new NullPointerException("ID cannot be null");
        }
        if(learnerId.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        //Normalize
        String identifier = learnerId.strip().toLowerCase(Locale.ROOT);
        if(!learners.containsKey(identifier)) {
            throw new IllegalArgumentException("Learner doesn't exist");
        }
        //Get the report with the calculation policy of this Grade Book
        ResultReport report = calculationPolicy.calculate(learners.get(identifier).getGrades(), new ArrayList<>(assessments.values()));
        report.printReport();
    }

    public void viewGradingPolicy() {
        calculationPolicy.viewGradingPolicy();
    }
}