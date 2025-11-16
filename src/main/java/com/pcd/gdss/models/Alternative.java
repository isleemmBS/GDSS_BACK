package com.GDSS.react_agent.model;

public class Alternative {
    private String name;
    private Double score;

    // Default constructor (required for JSON deserialization if using Jackson)
    public Alternative() {
    }

    // Constructor with name and score
    public Alternative(String name, Double score) {
        this.name = name;
        this.score = score;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    // toString (optional, for debugging)
    @Override
    public String toString() {
        return "Alternative{name='" + name + "', score=" + score + "}";
    }
}