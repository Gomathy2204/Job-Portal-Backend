package com.jobportal.service;

import java.util.List;

import com.jobportal.model.JobEntity;

public interface JobService {
    void postJob(JobEntity job);
    List<JobEntity> getAllJobs();
}


