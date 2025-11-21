package com.aurionpro.test.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;



@Data
public class RegisterDto {

    @NotEmpty(message = "Name should not be null or empty.")
    private String name;

    @NotEmpty(message = "Email should not be null or empty.")
    @Email
    private String email;

    @NotEmpty(message = "Password should not be null or empty.")
    @Size(min = 6, message = "Password must be at least 6 characters long.")
    private String password;
}