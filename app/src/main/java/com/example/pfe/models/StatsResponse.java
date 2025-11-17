package com.example.pfe.models;

import com.google.gson.annotations.SerializedName;

public class StatsResponse {
    @SerializedName("activeJobs")
    private Integer activeJobs;
    
    @SerializedName("companies")
    private Integer companies;
    
    @SerializedName("students")
    private Integer students;

    public Integer getActiveJobs() {
        return activeJobs;
    }

    public void setActiveJobs(Integer activeJobs) {
        this.activeJobs = activeJobs;
    }

    public Integer getCompanies() {
        return companies;
    }

    public void setCompanies(Integer companies) {
        this.companies = companies;
    }

    public Integer getStudents() {
        return students;
    }

    public void setStudents(Integer students) {
        this.students = students;
    }
}

