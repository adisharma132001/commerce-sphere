package com.aditya.user_service.service;

import com.aditya.user_service.dto.RegisterUserRequest;
import com.aditya.user_service.dto.UserResponse;
import com.aditya.user_service.entity.User;

public interface UserService {
    UserResponse registerUser(RegisterUserRequest request);
}
