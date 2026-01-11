package com.animalrescue.rescue.controller;


import com.animalrescue.rescue.dto.LoginRequest;
import com.animalrescue.rescue.dto.LoginResponse;
import com.animalrescue.rescue.entity.User;
import com.animalrescue.rescue.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Register user
    @PostMapping
    public User registerUser(@RequestBody User user) {
        System.out.println("Received: " + user); // Check if email is null
        return userService.registerUser(user);
    }

    // Get all users
//    @GetMapping
//    public List<User> getAllUsers() {
//        return userService.getAllUsers();
//    }
//
//    // Get user by ID
//    @GetMapping("/{id}")
//    public Optional<User> getUserById(@PathVariable Long id) {
//        return userService.getUserById(id);
//    }
//
//    // Delete user
//    @DeleteMapping("/{id}")
//    public String deleteUser(@PathVariable Long id) {
//        userService.deleteUserById(id);
//        return "User with ID " + id + " deleted";
//    }

//    @PostMapping("/login")
//    public User login(@RequestBody LoginRequest loginRequest) {
//        return userService.login(loginRequest.getEmail(), loginRequest.getPassword());
//    }

//    @PostMapping("/login")
//    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
//        User user = userService.login(loginRequest.getEmail(), loginRequest.getPassword());
//
//        return new LoginResponse("Login successful", user.getName(), user.getEmail());
//
//    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest loginRequest) {
        return userService.login(loginRequest.getEmail(), loginRequest.getPassword());
    }


}
