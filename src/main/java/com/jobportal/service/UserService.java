package com.jobportal.service;

import java.util.List;

import com.jobportal.model.User;

public interface UserService {

    int registerUser(User user);

    User login(String email,String password);
    
    List<User> getAllUsers();
} 
