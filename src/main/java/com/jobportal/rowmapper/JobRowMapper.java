package com.jobportal.rowmapper;


import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.jobportal.model.JobEntity;

public class JobRowMapper implements RowMapper<JobEntity> {

    @Override
    public JobEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        JobEntity job = new JobEntity();
        job.setJobid(rs.getInt("job_id"));
        job.setTitle(rs.getString("title"));
        job.setCompanyName(rs.getString("companyName"));
        job.setLocation(rs.getString("location"));
        job.setSalary(rs.getString("salary"));
        return job;
    }
}
