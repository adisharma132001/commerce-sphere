package com.aditya.user_service.controller;
import com.aditya.user_service.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController{

    @GetMapping("/hello")
    public ApiResponse hello(){
        return new ApiResponse("Hello Aditya! Welcome to Commerce Sphere \uD83D\uDE80 ");
    }
}
