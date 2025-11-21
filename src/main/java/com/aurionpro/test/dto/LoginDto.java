package com.aurionpro.test.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class LoginDto {

    @NotEmpty(message = "Email should not be null or empty.")
    @Email
    private String email;

    @NotEmpty(message = "Password should not be null or empty.")
    private String password;
}