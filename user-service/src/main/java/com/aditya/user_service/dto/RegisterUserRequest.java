package com.aditya.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RegisterUserRequest {
    @NotBlank
    private String name;
    @Email
    private String email;
    @NotBlank
    private String password;

    public void setName(){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password=password;
    }

    public RegisterUserRequest(){

    }
    public RegisterUserRequest(String name, String email, String password){
        this.password=password;
        this.email=email;
        this.name=name;
    }
}
