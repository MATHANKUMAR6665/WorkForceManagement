package com.workforce.workforce_management.security.dto;

import java.util.Set;

public class LoginResponseDTO {

    private String email;
    private Set<String> roles;
    private String token;
    private String message;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(
            String email,
            Set<String> roles,
            String token,
            String message) {

        this.email = email;
        this.roles = roles;
        this.token = token;
        this.message = message;
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public String getToken() {
        return token;
    }

    public String getMessage() {
        return message;
    }
}