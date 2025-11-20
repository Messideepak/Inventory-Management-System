package com.example.InventoryManagement.service;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.core.dto.PaginationDto;
import com.example.InventoryManagement.dto.RequestProduct;
import com.example.InventoryManagement.entity.Product;
import org.springframework.http.ResponseEntity;

public interface ProductInventory {
    ResponseEntity<ApiResponse<?>> saveProduct(RequestProduct requestProduct);
    ResponseEntity<ApiResponse<?>>listProduct(PaginationDto paginationDto);
    ResponseEntity<ApiResponse<?>>deleteProduct(Integer id);
}
