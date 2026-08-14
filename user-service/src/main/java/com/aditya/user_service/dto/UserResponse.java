package com.aditya.user_service.dto;

public class UserResponse {

    private Long id;
    private String name;
    private String email;

    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public UserResponse(){

    }
    public UserResponse(Long id, String name, String email){
        this.id=id;
        this.name=name;
        this.email=email;
    }
}
