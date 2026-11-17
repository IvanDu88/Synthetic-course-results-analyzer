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

    //TODO: Needs method body
    public List<Assessment> getAssessments() {
        return List.copyOf(assessments.values());
    }

    /**
     This method will return an immutable snapshot of all the learners
     @return an immutable list of all learners in the grade book
     */
    public List<LearnerRecord> getLearners() {
        return List.copyOf(learners.values());
    }

    //TODO: Needs method body
    public boolean addAssessment(Assessment a) {
        if(a == null) {
        throw new NullPointerException("Assessment cannot be null");
        }

        if(assessments.containsKey(a.getId())) {
            return false;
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

        //If the id is already present in the learners map then return false
        if(learners.containsKey(learner.getId()))
            return false;

        //Otherwise add the learner to the map and return true
        learners.put(learner.getId(), learner);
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
     * @throws IllegalArgumentException if learnerId/assessmentId is blank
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

        //Make sure that the learner and the assessment exist
        if(learners.containsKey(learnerIdentifier)&&assessments.containsKey(assessmentIdentifier)) {
            //Call addNewGrade in the LearnerRecord class to add it to the individual learners grade map and return if it was
            //Successful or not
            return learners.get(learnerIdentifier).addNewGrade(assessmentIdentifier, score);
        } else {
            return false;
        }
    }

    //TODO: Needs method body
    public boolean removeAssessment(String id) {
        if(id == null) {
        throw new NullPointerException("ID cannot be null");
        }

        if(id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }

        String identifier = id.strip().toLowerCase(Locale.ROOT);

        if(assessments.containsKey(identifier)) {
            assessments.remove(identifier);
            return true;
        }

        return false;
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

    //TODO: Needs method body
    //This method is used for students who want to see what their final projected grade would be
    //if they got a certain grade on a certain assignment
    public List<Double> projectFinalGrade() {
        return null;
    }

    /**
     * This method will delegate to other methods to calculate and print out the specific learners report
     * @param learnerId must be a valid id, it is normalized before use by stripping leading and trailing whitespace and lower cased using
     * Locale.ROOT and must not be null or blank
     * @throws NullPointerException if learnerId is null
     * @throws IllegalArgumentException if learnerId is blank or learner does not exist
     */
    //TODO: Connect to ResultReport/ReportFormatter so it actually prints it out with the format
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
    }
}
