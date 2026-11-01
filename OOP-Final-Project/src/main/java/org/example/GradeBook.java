package org.example;

import java.util.List;

public class GradeBook implements CalculationPolicy{
    private Assessment[] assessments;
    private LearnerRecord[] learners;

    //TODO: Needs method body
    public Assessment[] getAssessments() {
        return null;
    }

    public LearnerRecord[] getLearners() {
        return null;
    }

    //TODO: Needs method body
    public ResultReport[] getLearnerReport() {
        return null;
    }

    //TODO: Needs method body
    public void addAssessment(Assessment a) {
    }

    public void addLearner(LearnerRecord l) {

    }

    //TODO: Needs method body
    //This method is used for students who want to see what their final projected grade would be
    //if they got a certain grade on a certain assignment
    public List<Double> projectFinalGrade() {
        return null;
    }
}
