package com.example.InventoryManagement.controller;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.core.dto.PaginationDto;
import com.example.InventoryManagement.dto.RequestProduct;
import com.example.InventoryManagement.service.ProductInventory;
import com.example.InventoryManagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductController
{
    private final ProductInventory productService;
    public  ProductController(ProductInventory productService){
        this.productService=productService;}
    @PostMapping("/save")
    public ResponseEntity<ApiResponse<?>>saveProduct(@RequestBody @Valid RequestProduct requestProduct)
    {
        return productService.saveProduct(requestProduct);
    }
    @PostMapping("/list")
    public ResponseEntity<?>listProduct(@RequestBody @Valid PaginationDto paginationDto)
    {
        return productService.listProduct(paginationDto);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable( "id") Integer id)
    {
        return productService.deleteProduct(id);
    }

    }

