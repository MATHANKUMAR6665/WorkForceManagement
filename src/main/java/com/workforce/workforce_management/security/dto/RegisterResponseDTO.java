package com.workforce.workforce_management.security.dto;

public class RegisterResponseDTO {

    private Long userId;
    private String email;
    private String message;

    public RegisterResponseDTO() {
    }

    public RegisterResponseDTO(
            Long userId,
            String email,
            String message) {

        this.userId = userId;
        this.email = email;
        this.message = message;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getMessage() {
        return message;
    }
}