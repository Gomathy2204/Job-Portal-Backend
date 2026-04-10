package com.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.model.AuthRequest;
import com.jobportal.model.User;
import com.jobportal.service.UserService;
import com.jobportal.util.JwtUtil;

import java.util.HashMap;
import java.util.Map;


@RestController
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.getAllUsers().stream().anyMatch(u -> u.getEmail().equals(user.getEmail()))) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }
        
        // Transform role to ensure consistency
        if (user.getRole() != null) {
            String role = user.getRole().toUpperCase().replace(" ", "_");
            // Allow only specific roles if needed, or just normalize
            user.setRole(role);
        } else {
             return ResponseEntity.badRequest().body("Role is required");
        }

        userService.registerUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {

        User user = userService.login(
            request.getEmail(),
            request.getPassword()
        );

        if (user == null) {
            return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid User");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        Map<String, String> responseBody = new HashMap<>();
        responseBody.put("token", token);
        responseBody.put("userName", user.getName());
        responseBody.put("role", user.getRole());

        return ResponseEntity.ok(responseBody);
    }
}
