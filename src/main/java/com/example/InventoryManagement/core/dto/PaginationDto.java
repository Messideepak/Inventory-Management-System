package com.example.InventoryManagement.core.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaginationDto {
        @Min(value=0, message = "page number should be positive")
        @NotNull(message="page cannot be blank")
        private int page;

        @Min(value=1, message = "minimum value should be 1")
        @NotNull(message="size cannot be blank")
        private int size;

        private String keyword;
}
