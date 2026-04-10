package com.jobportal.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import com.jobportal.model.JobEntity;

import com.jobportal.rowmapper.JobRowMapper;




@Repository
public class ApplicationDAO {
    

    @Autowired
    private JdbcTemplate jdbcTemplate;

    

    public int applyJob(int jobid, int seekerid){
        String sql = "INSERT INTO applications(job_id,seeker_id) VALUES(?,?)";


        return jdbcTemplate.update(sql, jobid,seekerid);
    }


    public boolean alreadyApplied(int jobid,int seekerid){

        String sql = "SELECT COUNT(*) FROM applications WHERE job_id=? AND seeker_id=?";
        
        int count = jdbcTemplate.queryForObject(sql, Integer.class, jobid, seekerid);
        return count > 0;
    }

    public List<JobEntity>getAppliedJobs(int userId){
        String sql = "SELECT j.* FROM jobs j JOIN applications a ON j.job_id = a.job_id WHERE a.seeker_id =?";


         return jdbcTemplate.query(sql, new JobRowMapper(), userId);
    }


    
}
