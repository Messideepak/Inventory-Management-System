package com.example.InventoryManagement.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> implements Serializable {
    private boolean success;
    private String message;
    private Integer statusCode;
    @JsonFormat(pattern = "yyyy-MM-DD HH-MM-SS")
    private LocalDateTime timestamp;
    private T data;

    public ApiResponse(boolean success, String message, Integer statusCode, LocalDateTime timestamp){
        this.success = success;
        this.message = message;
        this.statusCode = statusCode;
        this.timestamp = timestamp;

    }
}