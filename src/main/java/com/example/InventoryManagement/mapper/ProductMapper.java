package com.example.InventoryManagement.mapper;

import com.example.InventoryManagement.dto.RequestProduct;
import com.example.InventoryManagement.entity.Product;
import com.example.InventoryManagement.entity.Suppliers;
import com.example.InventoryManagement.repo.SuppliersRepo;
import jakarta.persistence.EntityNotFoundException;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,componentModel = MappingConstants.ComponentModel.SPRING)
public class ProductMapper {
    @Autowired
    private SuppliersRepo suppliersRepo;

    public Product createProduct(RequestProduct requestProduct) {
        Optional<Suppliers> suppliers = suppliersRepo.findById(requestProduct.getSupplier());
        if (suppliers.isEmpty()) {
            throw new RuntimeException("Supplier not found");
        }
        Product product = new Product();
        product.setFullName(requestProduct.getFullName());
        product.setPrice(requestProduct.getPrice());
        product.setQuantity(requestProduct.getQuantity());
        product.setCategory(requestProduct.getCategory());
        product.setSupplier(suppliers.get());
        return product;



    }
}
