package com.aditya.user_service.serviceImpl;

import com.aditya.user_service.dto.RegisterUserRequest;
import com.aditya.user_service.dto.UserResponse;
import com.aditya.user_service.entity.User;
import com.aditya.user_service.repo.UserRepo;
import com.aditya.user_service.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.PasswordAuthentication;

@Service
public
class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder){

        this.userRepo=userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse registerUser(RegisterUserRequest request) {
        User user= new User(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );
        User savedUser = userRepo.save(user);

        System.out.println("ID BEFORE RESPONSE = " + savedUser.getId());

        UserResponse response= new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
        System.out.println("RESPONSE ID = " + response.getId());
        return response;
    }
}
