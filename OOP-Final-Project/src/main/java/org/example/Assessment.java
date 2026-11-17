package org.example;
import java.util.Locale;

public class Assessment {
    private final String id;
    private final double weight;

    public Assessment(String id, double weight) {
        if(id == null) {
            throw new NullPointerException("ID cannot be null");
        }
        if(id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        if(weight <= 0 || weight > 100) {
            throw new IllegalArgumentException("Weight must be between 0 and 100");
        }

        this.id = id.strip().toLowerCase(Locale.ROOT);
        this.weight = weight;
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
}
