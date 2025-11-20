package com.example.InventoryManagement.dto;


import lombok.Data;

import java.io.Serializable;

@Data
public class ListSuppliers implements Serializable {
    private String fullName;
    private String address;
    private String email;
    private String password;
}
