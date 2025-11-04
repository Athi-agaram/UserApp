package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        Optional<User> existingUser = service.login(user.getEmail(), user.getPassword());
        return existingUser.isPresent()
                ? "Login successful! Welcome " + existingUser.get().getName()
                : "Invalid email or password";
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }
}
