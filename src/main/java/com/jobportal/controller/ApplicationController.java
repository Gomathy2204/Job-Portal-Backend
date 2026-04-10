package com.jobportal.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.model.JobEntity;
import com.jobportal.service.ApplicationService;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    

    @PostMapping("/apply/{jobId}")
    public ResponseEntity<?> applyJob(@PathVariable int jobId) {
        try {
            applicationService.applyJob(jobId);
            return ResponseEntity.ok("Job applied successfully");
        }catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }




    @GetMapping("/test-role")
    public String testRole(Authentication auth) {
        return auth.getAuthorities().toString();
    }
    @GetMapping("/my")
    public ResponseEntity<List<JobEntity>> getmyAppliedJobs() {
        return ResponseEntity.ok(applicationService.getMyAppliedJobs());
    }
}
