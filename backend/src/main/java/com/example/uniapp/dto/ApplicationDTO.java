package com.example.uniapp.dto;

import com.example.uniapp.model.ApplicationStatus;

public class ApplicationDTO {

    private Integer applicationId;
    private Long studentId;
    private Long teacherId;
    private String studentName;
    private String teacherName;
    private String appComment;
    private ApplicationStatus appStatus;

    public ApplicationDTO() {
    }

    public ApplicationDTO(Integer applicationId, Long studentId, Long teacherId,
                          String studentName, String teacherName,
                          String appComment, ApplicationStatus appStatus) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.teacherId = teacherId;
        this.studentName = studentName;
        this.teacherName = teacherName;
        this.appComment = appComment;
        this.appStatus = appStatus;
    }

    public Integer getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Integer applicationId) {
        this.applicationId = applicationId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getAppComment() {
        return appComment;
    }

    public void setAppComment(String appComment) {
        this.appComment = appComment;
    }

    public ApplicationStatus getAppStatus() {
        return appStatus;
    }

    public void setAppStatus(ApplicationStatus appStatus) {
        this.appStatus = appStatus;
    }
}