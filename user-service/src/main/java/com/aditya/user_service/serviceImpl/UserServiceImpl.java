package com.aditya.user_service.serviceImpl;

import com.aditya.user_service.dto.RegisterUserRequest;
import com.aditya.user_service.entity.User;
import com.aditya.user_service.repo.UserRepo;
import com.aditya.user_service.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo){
        this.userRepo=userRepo;
    }

    @Override
    public User registerUser(RegisterUserRequest request) {
        User user= new User(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );
        return userRepo.save(user);
    }
}
