package com.example.uniapp.model;

public enum Degree {
    NONE("None"),
    PHD("PhD"),
    DOCTOR("Doctor");

    private final String displayName;

    Degree(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}