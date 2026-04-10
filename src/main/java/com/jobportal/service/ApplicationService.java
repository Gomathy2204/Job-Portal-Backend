package com.jobportal.service;

import java.util.List;

import com.jobportal.model.JobEntity;

public interface ApplicationService {
    void applyJob(int jobid);

    List<JobEntity> getMyAppliedJobs();

}
