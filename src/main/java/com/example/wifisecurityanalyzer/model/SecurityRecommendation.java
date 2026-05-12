package com.example.wifisecurityanalyzer.model;

public class SecurityRecommendation {
    private final String title;
    private final String details;
    private final String priority;

    public SecurityRecommendation(String title, String details, String priority) {
        this.title = title;
        this.details = details;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public String getDetails() {
        return details;
    }

    public String getPriority() {
        return priority;
    }
}
