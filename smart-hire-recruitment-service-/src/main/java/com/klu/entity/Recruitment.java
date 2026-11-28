package com.klu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "recruitment")
public class Recruitment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long applicationId;

    private String stage;

    private String interviewDate;

    private String result;

    private String updatedDate;

    public Recruitment() {
    }

    public Recruitment(Long applicationId, String stage,
                       String interviewDate, String result,
                       String updatedDate) {
        this.applicationId = applicationId;
        this.stage = stage;
        this.interviewDate = interviewDate;
        this.result = result;
        this.updatedDate = updatedDate;
    }

    public Long getId() {
        return id;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }

    public String getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(String interviewDate) {
        this.interviewDate = interviewDate;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(String updatedDate) {
        this.updatedDate = updatedDate;
    }
}