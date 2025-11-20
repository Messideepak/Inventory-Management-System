package com.example.InventoryManagement.dto;

import lombok.Data;

@Data
public class ListProduct {
    private Integer id;
    private String category;
    private String full_name;
    private Integer quantity;
    private Double price;

}
