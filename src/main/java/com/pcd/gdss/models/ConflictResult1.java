package com.GDSS.react_agent.model;

public class ConflictResult {
    private boolean hasConflict;
    private String details;
    private Alternative topAlternative; // Used if no conflict

    // Getters and setters
    public boolean isHasConflict() {
        return hasConflict;
    }

    public void setHasConflict(boolean hasConflict) {
        this.hasConflict = hasConflict;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Alternative getTopAlternative() {
        return topAlternative;
    }

    public void setTopAlternative(Alternative topAlternative) {
        this.topAlternative = topAlternative;
    }
}