package com.jobportal.service.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.jobportal.dao.ApplicationDAO;

import com.jobportal.dao.UserDAO;
import com.jobportal.model.JobEntity;
import com.jobportal.model.User;
import com.jobportal.service.ApplicationService;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationDAO applicationDAO;

    @Autowired
    private UserDAO userDAO;

   

    @Override
    public void applyJob(int jobId) {

        // Get logged-in email
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        // Get user from DB 
        User user = userDAO.findByEmail(email);

        // if (!user.getRole().replace(" ", "_").equals("JOB_SEEKER")) {
        //     throw new RuntimeException("Only Job Seekers can apply");
        // }

        // Check duplicate apply
        if (applicationDAO.alreadyApplied(jobId, user.getUserid())) {
            throw new RuntimeException("Already applied for this job");
        }

        //Apply job
        applicationDAO.applyJob(jobId, user.getUserid());
    }

    @Override
    public List<JobEntity> getMyAppliedJobs() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userDAO.findByEmail(email);
        System.out.println("Logged in user id: " + user.getUserid());
        

        return applicationDAO.getAppliedJobs(user.getUserid());
    }

    

    
}

