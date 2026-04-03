package com.example.demo.service;
import org.springframework.stereotype.Service;
import com.example.demo.entity.User;

import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // Register user
    public String register(User user) {
        repo.save(user);
        return "User Registered";
    }

    // Login user
    public String login(String username, String password) {
        User user = repo.findByUsername(username).orElse(null);

        if (user != null && user.getPassword().equals(password)) {
            return "Login Success";
        }
        return "Invalid Credentials";
    }
}