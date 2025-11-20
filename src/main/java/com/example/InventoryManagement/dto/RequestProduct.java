package com.example.InventoryManagement.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class RequestProduct {
    @NotBlank(message="name cannot be empty")
    private String fullName;
    @NotBlank(message="select the category")
    private String category;
    @PositiveOrZero(message="quantity cannot be negative")
    private int quantity;
    @PositiveOrZero(message="price cannot be negative")
    private double price;
    @NotNull(message = "Supplier cannot be null")
    private Integer supplier;

}
