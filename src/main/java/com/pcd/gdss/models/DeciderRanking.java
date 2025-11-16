package com.GDSS.react_agent.model;

import java.util.List;

public class DeciderRanking {
    private String deciderId;
    private List<Alternative> rankedAlternatives;

    // Getters and setters
    public String getDeciderId() {
        return deciderId;
    }

    public void setDeciderId(String deciderId) {
        this.deciderId = deciderId;
    }

    public List<Alternative> getRankedAlternatives() {
        return rankedAlternatives;
    }

    public void setRankedAlternatives(List<Alternative> rankedAlternatives) {
        this.rankedAlternatives = rankedAlternatives;
    }
}