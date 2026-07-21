package com.restaurant.Security.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDTO {


    @NotBlank(message = "Full name is required")
    private String fullName;


    @Email(message = "Invalid email")
    private String email;


    private String phone;


    @NotBlank(message = "Password is required")
    private String password;


    private String role;

}