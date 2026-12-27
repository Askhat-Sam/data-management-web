package com.finalproject.document.management.model;

public enum InvestigationStage {
    INVESTIGATION_IN_PROGRESS("Investigation report writing"),
    INVESTIGATION_REPORT_UNDER_APPROVAL("Investigation report under approval"),
    RECOMMENDATION_IMPLEMENTATION("Recommendation implementation");
    private final String description;
    InvestigationStage(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }
    @Override
    public String toString() {
        return description;
    }
}
