package com.example.InventoryManagement.core.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaginationDto {
        @Min(value=0, message = "hhh")
        @NotNull(message="hhhhhhh")
        private int page;

        @Min(value=1, message = "hhh")
        @NotNull(message="hhhhhhh")
        private int size;

        private String keyword;
}
