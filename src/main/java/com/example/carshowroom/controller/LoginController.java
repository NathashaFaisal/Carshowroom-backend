package com.example.carshowroom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.carshowroom.dto.LoginRequest;
import com.example.carshowroom.model.User;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    // Hardcoded users for demonstration
    private final User adminUser = new User("admin", "admin123", "ADMIN");
    private final User employeeUser = new User("employee", "emp123", "EMPLOYEE");

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        if (request.getUsername().equals(adminUser.getUsername()) &&
            request.getPassword().equals(adminUser.getPassword())) {
            return "✅ Admin login successful! Welcome " + request.getUsername() + ".";
        }
        else if (request.getUsername().equals(employeeUser.getUsername()) &&
                 request.getPassword().equals(employeeUser.getPassword())) {
            return "✅ Employee login successful! Welcome " + request.getUsername() + ".";
        }
        else {
            return "❌ Invalid username or password.";
        }
    }

    @GetMapping("/")
    public String home() {
        return "🚗 Car Showroom Login API is running... Use /login for admin or employee login.";
    }
}
