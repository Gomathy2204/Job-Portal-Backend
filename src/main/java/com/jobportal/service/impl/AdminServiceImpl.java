package com.jobportal.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.service.AdminService;
import com.jobportal.dao.UserDAO;;


@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private UserDAO UserDAO;

    @Override
    public void blockUser(int userId){
        int rows= UserDAO.blockUser(userId);

        if(rows == 0){
            throw new RuntimeException("User Not Found");
        }
    }


    

}
