package com.jobportal.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.jobportal.dao.JobDAO;
import com.jobportal.dao.UserDAO;
import com.jobportal.model.JobEntity;
import com.jobportal.model.User;
import com.jobportal.service.JobService;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobDAO jobDAO;

    @Autowired
    private UserDAO userDAO;

    @Override
    public void postJob(JobEntity job) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User recruiter = userDAO.findByEmail(email);

        if (recruiter == null) {
            throw new RuntimeException("Recruiter not found");
        }

        job.setRecruiter_id(String.valueOf(recruiter.getUserid()));

        jobDAO.postJob(job);   
    }

    @Override
    public List<JobEntity> getAllJobs() {
        return jobDAO.getAllJobs();
    }
}
