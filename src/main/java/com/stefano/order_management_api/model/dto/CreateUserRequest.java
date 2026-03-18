package com.stefano.order_management_api.model.dto;

import com.stefano.order_management_api.validation.PasswordConstraint;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public class CreateUserRequest {
    
    @NotBlank(message="Name is required")
    private String name;

    @Email(message="invalid Email")
    @NotBlank(message="Email is required")
    private String email;

    @PasswordConstraint(min = 10, max=30, message = "Password must be at least 10 characters long and contain both letters and numbers")
    private String password;

    public String getName() {
        return name;
    }   

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

}
