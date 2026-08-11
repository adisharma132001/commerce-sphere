package com.aditya.user_service.dto;

public class ApiResponse {
    private String message;

    public ApiResponse(String message){
        this.message=message;
    }

    public String getMessage() {
        return message;
    }
    
}
