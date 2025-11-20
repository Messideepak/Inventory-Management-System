package com.example.InventoryManagement.service;

import com.example.InventoryManagement.dto.RequestProduct;
import com.example.InventoryManagement.entity.Product;
import com.example.InventoryManagement.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;
    public Product saveProduct(RequestProduct requestProduct)
    {
        Product product = new Product();
        product.setId(product.getId());
        product.setFullName(product.getFullName());
        product.setPrice(product.getPrice());
        product.setQuantity(product.getQuantity());
        product.setCategory(product.getCategory());
        return productRepo.save(product);

    }
}
