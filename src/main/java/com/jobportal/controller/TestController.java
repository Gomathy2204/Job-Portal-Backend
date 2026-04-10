package com.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


import com.jobportal.model.User;
import com.jobportal.service.UserService;


@RestController
public class TestController {

    @Autowired
    private UserService userService;


    
   

    @PostMapping("/test-insert")
    public String inserUser(){
        User user = new User();
        user.setName("Gomathy Kumar");
        user.setEmail("gomathiKumar123@gmail.com");
        user.setPassword("1234567@"); 
        user.setRole("Admin");
        user.setStatus("ACTIVE");

        userService.registerUser(user);
        return "Data sucessfully inserted";
    }

    @GetMapping("/test-users")
    public List<User> getUsers(){
        return userService.getAllUsers();
    }


}


// http://localhost:8080/login?email=gomathiKumar123@gmail.com&password=123456@
