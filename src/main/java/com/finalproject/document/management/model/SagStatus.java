package com.finalproject.document.management.model;

public enum SagStatus {

    DISCUSSION_NOT_REQUIRED("SAG ME - discussion not required"),

    TO_BE_DISCUSSED("SAG ME - to be discussed"),

    KEEP_OPEN("SAG ME - keep open");

    private final String description;

    SagStatus(String description) {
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
