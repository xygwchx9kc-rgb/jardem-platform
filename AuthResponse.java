package com.luuumic.jardem.auth.dto;

public class AuthResponse {
    public Long userId;
    public String role;

    public AuthResponse(Long userId, String role) {
        this.userId = userId;
        this.role = role;
    }
}
