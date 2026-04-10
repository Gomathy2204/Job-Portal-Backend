package com.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {
    

    @Autowired
    private AdminService adminService;


    @PostMapping("/user/{id}/block")
    public ResponseEntity<String> blockUser(@PathVariable("id") int userId){
        adminService.blockUser(userId);

        return ResponseEntity.ok("User Blocked Successfully");
    }

    @GetMapping("/test")
    public String test() {
        return "ADMIN OK";
    }
}
