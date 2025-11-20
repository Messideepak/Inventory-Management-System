package com.example.InventoryManagement.controller;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.core.dto.PaginationDto;
import com.example.InventoryManagement.dto.DeleteSupplier;
import com.example.InventoryManagement.dto.RequestSuppliers;
import com.example.InventoryManagement.entity.Product;
import com.example.InventoryManagement.service.ProductInventory;
import com.example.InventoryManagement.service.SupplierInventory;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("api/suppliers")
public class SuppliersController {
    private final SupplierInventory supplierService;
    public SuppliersController(SupplierInventory supplierService) {this.supplierService = supplierService;}
    @PostMapping(value="/save",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?>saveSuppliers(
            @RequestPart (value="data") @Valid RequestSuppliers requestSuppliers,
            @RequestPart(value = "profilePicture", required = false) MultipartFile profilePicture)
    {

        ApiResponse<?> apiResponse= supplierService.saveSuppliers(requestSuppliers,profilePicture);
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }
    @PostMapping("/list")
    public ResponseEntity<?>getAllSuppliers(@RequestBody @Valid PaginationDto paginationDto)

    {
        ApiResponse<?> apiResponse= supplierService.listSupplier(paginationDto);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }
    @PostMapping("/delete/{id}")
    public ResponseEntity<?>deleteSuppliers(@RequestBody @Valid DeleteSupplier deleteSupplier)
    {
        ApiResponse<?> apiResponse= supplierService.deleteSuppliers(deleteSupplier);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }
}
