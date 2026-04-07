package com.luuumic.jardem.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterRequest {

    @NotBlank
    public String fullName;

    @Email @NotBlank
    public String email;

    @NotBlank
    public String password;

    @NotBlank
    public String city;

    // optional extras (used depending on role)
    public String district;
    public String needsNote;
}