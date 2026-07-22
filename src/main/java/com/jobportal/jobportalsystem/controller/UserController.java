package com.jobportal.jobportalsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.jobportal.jobportalsystem.dto.LoginRequest;
import com.jobportal.jobportalsystem.dto.LoginResponse;
import com.jobportal.jobportalsystem.dto.UserResponseDTO;
import com.jobportal.jobportalsystem.entity.User;
import com.jobportal.jobportalsystem.service.UserService;

@RestController
@RequestMapping("/users")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    // Register User
    @PostMapping("/add")
    public String addUser(@Valid @RequestBody User user) {
        userService.saveUser(user);
        return "User saved successfully!";
    }

    // Login User
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }

    // Get All Users
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get User By Id (DTO)
    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Integer id) {

        User user = userService.getUserById(id);

        return new UserResponseDTO(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }

    // Update User
    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable Integer id,
                           @Valid @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // Delete User
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return "User deleted successfully!";
    }
}