package com.jobportal.model;


public class User {
   
    private int userid;
    private String name;
    private String email;
    private String password;
    private String role;
    private String status;
    
    public int getUserid() {
        return userid;
    }
    public void setUserid(int userid) {
        this.userid = userid;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

}


// ('Admin User' , 'admin123@gmail.com', 'admin1234', 'ADMIN'),
// ('Recruiter User' , 'recruiter123@gmail.com', 'recruiter1234', 'RECRUITER'),
// ('Seeker User' , 'seeker123@gmail.com', 'seeker1234', 'JOB SEEKER');
