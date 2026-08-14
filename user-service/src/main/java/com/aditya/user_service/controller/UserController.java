package com.aditya.user_service.controller;

import com.aditya.user_service.dto.RegisterUserRequest;
import com.aditya.user_service.dto.UserResponse;
import com.aditya.user_service.entity.User;
import com.aditya.user_service.service.UserService;
import com.aditya.user_service.serviceImpl.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }


    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterUserRequest request){
        return userService.registerUser(request);
    }

}
