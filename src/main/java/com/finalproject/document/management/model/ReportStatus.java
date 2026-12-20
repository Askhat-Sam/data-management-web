package com.finalproject.document.management.model;

public enum ReportStatus {
    NOT_DEFINED("Not defined"),
    IN_PROGRESS("In progress"),
    CLOSED("Closed");

    private final String description;

    ReportStatus(String description) {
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
