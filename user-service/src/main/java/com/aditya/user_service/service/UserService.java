package com.aditya.user_service.service;

import com.aditya.user_service.dto.RegisterUserRequest;
import com.aditya.user_service.entity.User;

public interface UserService {
    User registerUser(RegisterUserRequest request);
}
