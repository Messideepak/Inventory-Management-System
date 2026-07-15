package com.example.InventoryManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
public class RequestSuppliers {
    @NotBlank(message="first name should be vald")
    private String fullName;
    @NotBlank(message="address shoud be given")
    private String address;
    @Email(message="email should be valid")
    private String email;
    private String password;
    private String role;

}
