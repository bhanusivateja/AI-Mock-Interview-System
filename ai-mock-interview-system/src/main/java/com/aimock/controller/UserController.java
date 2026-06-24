package com.aimock.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aimock.ai_mock_interview_system.User;
import com.aimock.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Register user
    @PostMapping
    public User saveUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    // Login user
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        User existingUser = userService.loginUser(user);

        if (existingUser != null) {
            return "Login Successful";
        }

        return "Invalid Email or Password";
    }

}