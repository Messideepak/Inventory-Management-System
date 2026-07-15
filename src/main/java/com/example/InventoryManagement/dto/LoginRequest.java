package com.example.InventoryManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter



public class LoginRequest {
    @Email @NotBlank(message="Email cannot be blank")
    private String email;
    private String password;
}
