package org.example;

import java.util.*;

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
     * @throws NullPointerException if name or id is null
     * @throws IllegalArgumentException if name or id is blank
     */
    public LearnerRecord(String name, String id) {
        if(name==null) {
            throw new NullPointerException("Name cannot be null");
        }
        if(name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        if(id==null) {
            throw new NullPointerException("ID cannot be null");
        }
        if(id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        this.name = name;
        this.id = id.strip().toLowerCase(Locale.ROOT);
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
     * Returns the map of grades
     * @return an immutable live view with the map of grades
     */
    public Map<String, Score> getGrades() {
        return Collections.unmodifiableMap(grades);
    }

    /**
     * Adds a new grade to an assessment with the given id if the assessment exists or doesn't already have a grade
     * @param assessment must not be null
     * @param score must not be null
     * @throws NullPointerException if assessment/assessmentId or score is null
     * @throws IllegalArgumentException if assessmentId is blank or score>maxScore
     * @return true for successful add, false for unsuccessful add
     */
    public boolean addNewGrade(Assessment assessment, Score score) {
        if(assessment==null) {
            throw new NullPointerException("Assessment cannot be null");
        }
        String assessmentId = assessment.getId();
        if(assessmentId==null) {
            throw new NullPointerException("Assessment ID cannot be null");
        }
        if(assessmentId.isBlank()) {
            throw new IllegalArgumentException("Assessment ID cannot be blank");
        }
        if(score==null) {
            throw new NullPointerException("Score cannot be null");
        }
        if(assessment.getMaxScore()<score.getGrade()) {
            throw new IllegalArgumentException("Score cannot be greater than max score");
        }
        if(grades.containsKey(assessmentId)) {
            return false;
        } else {
            grades.put(assessmentId, score);
            return true;
        }
    }

    /**
     * This method will find and return an assignment based on the given id
     * @param id is not null and contains a valid id, id will be normalized with removing leading and trailing spaces and lower cased using Locale.ROOT
     * @throws NullPointerException if id is null
     * @throws IllegalArgumentException if id is blank
     * @return Optional.empty for a lookup that doesn't exist, Optional.of(Score) if the grade exists for that given assessment
     */
    public Optional<Score> findByAssessment(String id) {
        if(id==null) {
            throw new NullPointerException("ID cannot be null");
        }
        if(id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        //Normalize id
        String identifier = id.strip().toLowerCase(Locale.ROOT);
        //Check if the id exists in the grades map
        if(grades.containsKey(identifier)) {
            return Optional.of(grades.get(identifier));
        }
        return Optional.empty();
    }

    /**
     * This method will find assessments based on a score range
     * @param min must not be negative or greater than 100.0
     * @param max must not be negative or greater than 100.0 or less than min
     * @throws IllegalArgumentException if min>max or either of min/max is out of bounds
     * @return an immutable map of the assessment IDs and scores in the range given
     */
    public Map<String, Score> findByScoreRange(double min, double max) {
        if(min>max) {
            throw new IllegalArgumentException("Minimum cannot be greater than the maximum");
        }
        if(min<0||min>100) {
            throw new IllegalArgumentException("Minimum must be within the range of 0-100");
        }
        if(max<0||max>100) {
            throw new IllegalArgumentException("Maximum must be within the range of 0-100");
        }
        //Create a map to store the results
        Map<String, Score> result = new HashMap<>();
        //Iterate over all the keys and check if they are within the range
        for(String key: grades.keySet()) {
            double grade = grades.get(key).getGrade();
            if(grade>=min&&grade<=max) {
                result.put(key, grades.get(key));
            }
        }
        //Return and immutable copy of the map
        return Map.copyOf(result);
    }

    /**
     * This method will find assessments based on the category, ungraded assessments are marked as missing
     * @param assessments must not be null
     * @param category must not be null
     * @throws NullPointerException if category is null
     * @throws IllegalArgumentException if category is blank
     * @return an immutable map of the assessment IDs and scores with the category or blank if none exist
     */
    public Map<String, Score> findByCategory(List<Assessment> assessments, String category) {
        if(assessments==null) {
            throw new NullPointerException("Assessments cannot be null");
        }
        if(category==null) {
            throw new NullPointerException("Category cannot be null");
        }
        if(category.isBlank()) {
            throw new IllegalArgumentException("Category must not be blank");
        }
        //Normalize
        String normalizedCategory = category.strip();
        //Create a map to store the results
        Map<String, Score> result = new HashMap<>();
        //Iterate over all the assessments and check if they are the matching category
        for(Assessment a: assessments) {
            String key = a.getId();
            if(!a.getCategory().equals(normalizedCategory))
                continue;
            if(grades.get(key)==null) {
                result.put(key, new Score(0.0, 0, true));
            }else {
                result.put(key, grades.get(key));
            }
        }
        //Return and immutable copy of the map
        return Map.copyOf(result);
    }
}
