package com.jobportal.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.jobportal.dao.UserDAO;
import com.jobportal.model.User;
import com.jobportal.service.UserService;


@Service
public class UserServiceImpl implements UserService {
    

    @Autowired
    private UserDAO userDAO;

    

    @Override
    public int registerUser(User user){
        // Default status to ACTIVE so the user can log in immediately.
        // The login query filters by status = 'ACTIVE', so without this
        // newly registered users could never sign in.
        if (user.getStatus() == null) {
            user.setStatus("ACTIVE");
        }
        return userDAO.saveUser(user);
    }

    @Override
    public List<User> getAllUsers(){
        return userDAO.getAllUsers();
    }

    @Override
    public User login(String email , String password){
        System.out.println("Email Received: " + email);
        System.out.println("Password Received: " + password);

        return userDAO.getUserByEmailAndPassword(email, password);

        // System.out.println("User Received: " + user);
        // return user;
    }

    
}
