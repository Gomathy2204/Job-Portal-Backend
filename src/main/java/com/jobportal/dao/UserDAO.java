package com.jobportal.dao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.jobportal.model.User;


@Repository
public class UserDAO {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // insert user
    public int saveUser(User user){
        String sql = "INSERT INTO users(name,email,password,role,status) VALUES(?,?,?,?,?)";

        return jdbcTemplate.update(sql,
            user.getName(),
            user.getEmail(),
            user.getPassword(),
            user.getRole(),
            user.getStatus()
        );
    }
    //  get all user
    public List<User> getAllUsers(){
        String sql = "SELECT * FROM users";
//row mapping each row in db create a one user
        return jdbcTemplate.query(sql,new RowMapper<User>(){
            @Override
            public User mapRow(ResultSet rs, int rowNum)
            throws SQLException{
                User user = new User();             //get data from db then set it into a java opject
                user.setUserid(rs.getInt("user_id")); 
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                user.setStatus(rs.getString("status"));
                return user;
            }
        });
    }

    public User getUserByEmailAndPassword(String email, String password){

        String sql = "SELECT* FROM users WHERE email = ? AND password = ? AND status = 'ACTIVE'";

        List<User> user = jdbcTemplate.query(sql, new RowMapper<User>(){
            @Override
            public User mapRow(ResultSet rs, int rowNum)
            throws SQLException{
                User user = new User();             //get data from db then set it into a java opject
                user.setUserid(rs.getInt("user_id")); 
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                user.setStatus(rs.getString("status"));
                return user;
            }
        },email, password);

        return user.isEmpty() ? null :user.get(0);
    }

     public User findByEmail(String email){

        String sql = "SELECT* FROM users WHERE email = ?";

        List<User> user = jdbcTemplate.query(sql, new RowMapper<User>(){
            @Override
            public User mapRow(ResultSet rs, int rowNum)
            throws SQLException{
                User user = new User();             //get data from db then set it into a java opject
                user.setUserid(rs.getInt("user_id")); 
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                user.setStatus(rs.getString("status"));
                return user;

            }
        },email);

        return user.isEmpty() ? null : user.get(0);

    }

    public int blockUser(int userId) {
        String sql = "UPDATE users SET status = 'INACTIVE' WHERE user_id = ?";
        return jdbcTemplate.update(sql, userId);
    }

   

   
}
