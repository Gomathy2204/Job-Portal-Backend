package com.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.model.JobEntity;
import com.jobportal.service.JobService;
@RestController
@RequestMapping("/jobs")
public class JobController {
  


    @Autowired
    private JobService jobService;

    @PostMapping("/post")
    public String postJob(@RequestBody JobEntity job) {
        jobService.postJob(job);
        return "Job posted successfully";
    }

    @GetMapping("/all")
    public List<JobEntity> getJobs() {
        return jobService.getAllJobs();
    }


}
