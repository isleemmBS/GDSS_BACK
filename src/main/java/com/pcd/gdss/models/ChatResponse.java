package com.GDSS.react_agent.model;

public class ChatResponse {
    private String response;

    // Constructor for JSON serialization
    public ChatResponse() {}

    public ChatResponse(String response) {
        this.response = response;
    }

    // Getters and setters
    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}