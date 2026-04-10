package com.jobportal.model;

import java.time.LocalDateTime;

public class JobApplication {


    private int appid;
    private int jobid;
    private int seekerid;
    private String status;
    private LocalDateTime appliedAt;
    public int getAppid() {
        return appid;
    }
    public void setAppid(int appid) {
        this.appid = appid;
    }
    public int getJobid() {
        return jobid;
    }
    public void setJobid(int jobid) {
        this.jobid = jobid;
    }
    public int getSeekerid() {
        return seekerid;
    }
    public void setSeekerid(int seekerid) {
        this.seekerid = seekerid;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }
    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }
}
