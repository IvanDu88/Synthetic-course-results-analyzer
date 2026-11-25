package org.example;
import java.util.Locale;

/**
 * This class contains the individual assessment information with the id, weight, title, maxScore, and category
 */
public class Assessment {
    private String id;
    private double weight;
    private String title;
    private double maxScore;
    private String category;

    /**
     * Constructs a new assessment.
     * @param id must not be null or blank
     * @param weight must be greater than 0 and no greater than 100
     * @param title must not be null or blank
     * @param maxScore must be greater than 0
     * @param category must not be null or blank
     * @throws NullPointerException if any parameter is null
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Assessment(String id, double weight, String title, double maxScore, String category) {

        if (id == null || title == null || category == null) {
            throw new NullPointerException("Assessment fields cannot be null");
        }

        if (id.isBlank() || title.isBlank() || category.isBlank()) {
            throw new IllegalArgumentException("Assessment fields cannot be blank");
        }

        if (!Double.isFinite(weight) || weight <= 0 || weight > 100) {
            throw new IllegalArgumentException("Weight must be greater than 0 and at most 100");
        }

        if (!Double.isFinite(maxScore) || maxScore <= 0) {
            throw new IllegalArgumentException("Maximum score must be greater than 0");
        }

        this.id = id.strip().toLowerCase(Locale.ROOT);
        this.weight = weight;
        this.title = title.strip();
        this.maxScore = maxScore;
        this.category = category.strip();
    }

    /**
     * This method returns the id of the assessment
     * @return the id of the assessment
     */
    public String getId() {
        return this.id;
    }

    /**
     * This method returns the weight of an assessment
     * @return the weight of the assessment
     */
    public double getWeight() {
        return this.weight;
    }

    /**
     * This method returns the assessment title
     * @return assesment title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * This method returns the maximum score
     * @return maximum score
     */
    public double getMaxScore() {
        return this.maxScore;
    }

    /**
     * This method returns the assessment category
     * @return assessment category
     */
    public String getCategory() {
        return this.category;
    }

}
