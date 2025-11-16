package com.GDSS.react_agent.model;

public class DecisionResponse {
    private Alternative finalAlternative;
    private String explanation;

    // Constructor for JSON serialization
    public DecisionResponse() {}

    public DecisionResponse(Alternative finalAlternative, String explanation) {
        this.finalAlternative = finalAlternative;
        this.explanation = explanation;
    }

    // Getters and setters
    public Alternative getFinalAlternative() {
        return finalAlternative;
    }

    public void setFinalAlternative(Alternative finalAlternative) {
        this.finalAlternative = finalAlternative;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}