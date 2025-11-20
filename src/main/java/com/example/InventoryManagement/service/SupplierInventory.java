package com.example.InventoryManagement.service;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.core.dto.PaginationDto;
import com.example.InventoryManagement.dto.DeleteSupplier;
import com.example.InventoryManagement.dto.RequestProduct;
import com.example.InventoryManagement.dto.RequestSuppliers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface SupplierInventory {
    ApiResponse<?> saveSuppliers(RequestSuppliers requestSuppliers, MultipartFile profilePicture);
    ApiResponse<?> listSupplier(PaginationDto paginationDto);
    ApiResponse<?> deleteSuppliers(DeleteSupplier deleteSupplier);
}

