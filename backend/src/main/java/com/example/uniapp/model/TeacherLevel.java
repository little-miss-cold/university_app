package com.example.uniapp.model;

public enum TeacherLevel {
    TEACHER_ASSISTANT("Teacher Assistant"),
    TEACHER("Teacher"),
    SENIOR_TEACHER("Senior Teacher"),
    ASSOCIATE_PROFESSOR("Associate Professor"),
    PROFESSOR("Professor");

    private final String displayName;

    TeacherLevel(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}