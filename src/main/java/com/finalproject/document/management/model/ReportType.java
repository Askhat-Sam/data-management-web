package com.finalproject.document.management.model;

public enum ReportType {
    AIR_ASTANA("Air Astana"),
    FLY_ARYSTAN("Fly Arystan");

    private final String description;

    ReportType(String description) {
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
