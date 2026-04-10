package com.jobportal.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.jobportal.model.JobEntity;

@Repository
public class JobDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int postJob(JobEntity job) {
        String sql = "INSERT INTO jobs(title, companyName,description, location, salary, recruiter_id) VALUES (?,?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                job.getTitle(),
                job.getCompanyName(),
                job.getDescription(),
                job.getLocation(),
                job.getSalary(),
                job.getRecruiter_id());
    }

    public List<JobEntity> getAllJobs() {
        String sql = "SELECT * FROM jobs";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            JobEntity job = new JobEntity();
            job.setJobid(rs.getInt("jobid"));
            job.setTitle(rs.getString("title"));
            job.setDescription(rs.getString("description"));
            job.setCompanyName(rs.getString("companyName"));
            job.setLocation(rs.getString("location"));
            job.setSalary(rs.getString("salary"));
            job.setRecruiter_id(rs.getString("recruiter_id"));
            return job;
        });
    }


}

