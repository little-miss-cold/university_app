package com.example.uniapp.model;

public enum UserType {
    TEACHER(1),
    STUDENT(2);

    private final int value;

    UserType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}