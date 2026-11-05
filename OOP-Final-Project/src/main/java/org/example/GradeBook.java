package org.example;

import java.util.List;
import java.util.Map;
/**
 This class stores all the information about each individual learner and assessment
 */
public class GradeBook {
    private Map<String, Assessment>[] assessments;
    private Map<String, LearnerRecord> learners;

    //TODO: Needs method body
    public Assessment[] getAssessments() {
        return null;
    }

    /**
     This method will return an immutable snapshot of all the learners
     @return an immutable list of all learners in the grade book
     */
    public List<LearnerRecord> getLearners() {
        return null;
    }

    //TODO: Needs method body
    public List<ResultReport> getLearnerReport() {
        return null;
    }

    //TODO: Needs method body
    public boolean addAssessment(Assessment a) {
        throw new UnsupportedOperationException("Requires Implementation");
    }

    /**
     * This method will add a new learner to the grade book if the learner is not already in the grade book
     * @param learner is not null
     * @throws NullPointerException if learner is null
     * @return true for successful add, false for unsuccessful add
     */
    public boolean addLearner(LearnerRecord learner) {
        return false;
    }

    //TODO: Needs method body
    public boolean removeAssessment(String id) {
        throw new UnsupportedOperationException("Requires Implementation");
    }

    /**
     * This method will remove a learner from the grade book if their id exists
     * @param id is not null, id will be normalized with removing leading and trailing spaces and lower cased using Locale.ROOT
     * @throws NullPointerException if id is null
     * @throws IllegalArgumentException if id is blank
     * @return true if successful removal, false if unsuccessful removal
     */
    public boolean removeLearner(String id) {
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
     * @param learnerId must be a valid id, it is normalized before use and must not be null or blank
     * @throws NullPointerException if learnerId is null
     * @throws IllegalArgumentException if learnerId is blank
     */
    public void generateReport(String learnerId) {

    }
}
