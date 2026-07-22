package com.jobportal.jobportalsystem.service;

import java.util.List;

import com.jobportal.jobportalsystem.dto.LoginRequest;
import com.jobportal.jobportalsystem.dto.LoginResponse;
import com.jobportal.jobportalsystem.entity.User;

public interface UserService {

    User saveUser(User user);

    LoginResponse login(LoginRequest request);

    List<User> getAllUsers();

    User getUserById(Integer id);

    User updateUser(Integer id, User user);

    void deleteUser(Integer id);

}