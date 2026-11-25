package org.example;

/**
 * This class stores information about the grade, days overdue, and if the assessment is missing or not to
 * help distinguish 0 from missing, and provides get methods to retrieve the information
 */
public class Score {
    private final double grade;
    private final int daysLate;
    private final boolean missing;

    /**
     * Constructor to create the score object
     * @param grade must be greater than or equal to 0.0
     * @param daysLate must be greater than or equal to 0
     * @param missing true or false indicating if it is missing to distinguish 0 from missing
     * @throws IllegalArgumentException if grade is out of bounds or days late is negative
     */
    public Score(double grade, int daysLate, boolean missing) {
        if(!Double.isFinite(grade) || grade<0) {
            throw new IllegalArgumentException("Grade must be greater than or equal to 0");
        }
        if(daysLate<0) {
            throw new IllegalArgumentException("Days late cannot be less than 0");
        }
        if(daysLate>0&&missing) {
            throw new IllegalArgumentException("Assessment cannot be both late and missing");
        }
        this.grade = grade;
        this.daysLate = daysLate;
        this.missing = missing;
    }

    /**
     * This method returns the grade
     * @return the grade
     */
    public double getGrade() {
        return grade;
    }

    /**
     * This method returns the amount of days the assignment was overdue
     * @return the days late
     */
    public int getDaysLate() {
        return daysLate;
    }

    /**
     * This method returns if the assignment is missing to distinguish 0 from missing
     * @return true or false
     */
    public boolean isMissing() {
        return missing;
    }
}
