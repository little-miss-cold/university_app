package com.example.uniapp.dto;

import java.math.BigDecimal;

public class StudentProfileDTO {

    private Long userId;
    private String fullName;
    private Integer course;
    private String department;
    private String groupName;
    private BigDecimal averageGrade;
    private String workExperience;
    private String extraCredits;
    private String mailAddress;
    private String tgTag;
    private String vkLink;

    public StudentProfileDTO() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getCourse() {
        return course;
    }

    public void setCourse(Integer course) {
        this.course = course;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public BigDecimal getAverageGrade() {
        return averageGrade;
    }

    public void setAverageGrade(BigDecimal averageGrade) {
        this.averageGrade = averageGrade;
    }

    public String getWorkExperience() {
        return workExperience;
    }

    public void setWorkExperience(String workExperience) {
        this.workExperience = workExperience;
    }

    public String getExtraCredits() {
        return extraCredits;
    }

    public void setExtraCredits(String extraCredits) {
        this.extraCredits = extraCredits;
    }

    public String getMailAddress() {
        return mailAddress;
    }

    public void setMailAddress(String mailAddress) {
        this.mailAddress = mailAddress;
    }

    public String getTgTag() {
        return tgTag;
    }

    public void setTgTag(String tgTag) {
        this.tgTag = tgTag;
    }

    public String getVkLink() {
        return vkLink;
    }

    public void setVkLink(String vkLink) {
        this.vkLink = vkLink;
    }
}