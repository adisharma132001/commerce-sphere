package com.aditya.user_service.dto;

import java.util.Map;

public class ApiErrorResponse {
    private String message;
    private Map<String ,String> errors;

    public String getMessage(){
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }
    public ApiErrorResponse(String message, Map<String, String> errors) {
        this.message = message;
        this.errors = errors;
    }
    public ApiErrorResponse(){}
}
