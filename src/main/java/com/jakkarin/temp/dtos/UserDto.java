package com.jakkarin.temp.dtos;

import jakarta.validation.constraints.NotBlank;

public class UserDto {
    //name,email
    private String name;

    @NotBlank(message = "Email is required")
    private String email;

    public UserDto(String name,String email){
        this.name = name;
        this.email = email;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }
  
}
