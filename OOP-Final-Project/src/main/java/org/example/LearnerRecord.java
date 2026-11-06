package org.example;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * This class is the individual learners information with their name, id and grades per assessment, with get methods to retrieve
 * information and also add grades to assessments, search for assessments using assessment id or score ranges
 */
public class LearnerRecord {
    private String name;
    private String id;
    private Map<String, Score> grades;

    /**
     * Constructor for LearnerRecord allows for a new learner to be created
     * @param name must not be null or blank
     * @param id must not be null or blank, id will be normalized by stripping leading and trailing spaces and lowercased by
     * using LocaleROOT
     */
    public LearnerRecord(String name, String id) {
        if(name==null||name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if(id==null||id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be null or blank");
        }
        this.name = name;
        this.id = id.strip().toLowerCase(Locale.ROOT);;
        grades = new HashMap<String, Score>();
    }

    /**
     * Returns the learners name
     * @return the learners name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the learner ID
     * @return the learners ID
     */
    public String getId() {
        return this.id;
    }

    /**
     * Adds a new grade to an assessment with the given id if the assessment exists or doesn't already have a grade
     * @param id must not be null or blank and contains a valid id
     * @param score must not be null
     * @throws NullPointerException if id is null
     * @throws IllegalArgumentException if id is invalid/blank
     * @return true for successful add, false for unsuccessful add
     */
    public boolean addNewGrade(String id, Score score) {
        if(id==null) {
            throw new NullPointerException("Assessment ID cannot be null");
        }
        if(id.isBlank()) {
            throw new IllegalArgumentException("Assessment ID cannot be blank");
        }
        if(score==null) {
            throw new NullPointerException("Score cannot be null");
        }
        if(grades.containsKey(id)) {
            return false;
        } else {
            grades.put(id, score);
            return true;
        }
    }

    /**
     * This method will find and return an assignment based on the given id
     * @param id is not null and contains a valid id, id will be normalized with removing leading and trailing spaces and lower cased using Locale.ROOT
     * @throws NullPointerException if id is null
     * @throws IllegalArgumentException if id is blank
     * @return Optional.empty for a lookup that doesn't exist, Optional.of(Score) if the assessment exists
     */
    public Optional<Score> findByAssessment(String id) {
        return Optional.empty();
    }

    /**
     * This method will find assessments based on a score range
     * @param min must not be negative or greater than 100.0/max
     * @param max must not be negative or greater than 100.0 or less than max
     * @throws IllegalArgumentException if min>max or either of min/max is out of bounds
     * @return a map of the assessments in the range
     */
    public Map<Assessment, Score> findByScoreRange(double min, double max) {
        return null;
    }

}
