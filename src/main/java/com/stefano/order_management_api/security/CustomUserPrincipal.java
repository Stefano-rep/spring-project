package com.stefano.order_management_api.security;

import java.util.UUID;


public class CustomUserPrincipal {
    private UUID userId;
    private String email;
    private String role;

    public CustomUserPrincipal(UUID userId,String email,String role){
        this.userId = userId;
        this.email = email;
        this.role = role;
    }

    public UUID getUserId(){return this.userId;}

    public String getEmail(){return this.email;}

    public String getRole() {return this.role;}
}
