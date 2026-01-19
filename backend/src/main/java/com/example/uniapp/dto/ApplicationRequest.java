package com.example.uniapp.dto;

public class ApplicationRequest {

    private Long teacherId;
    private String appComment;

    public ApplicationRequest() {
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public String getAppComment() {
        return appComment;
    }

    public void setAppComment(String appComment) {
        this.appComment = appComment;
    }
}