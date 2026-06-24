package com.aimock.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aimock.ai_mock_interview_system.User;
import com.aimock.ai_mock_interview_system.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Save user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Login user
    public User loginUser(User user) {

        return userRepository.findByEmailAndPassword(
                user.getEmail(),
                user.getPassword());

    }
}