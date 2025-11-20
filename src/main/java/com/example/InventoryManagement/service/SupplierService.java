package com.example.InventoryManagement.service;

import com.example.InventoryManagement.dto.RequestSuppliers;
import com.example.InventoryManagement.entity.Suppliers;
import com.example.InventoryManagement.repo.SuppliersRepo;
import jakarta.transaction.Transactional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service


public class SupplierService {
    @Autowired
    private SuppliersRepo suppliersRepo;
    public Suppliers saveSuppliers(RequestSuppliers requestSuppliers) {
        Suppliers suppliers = new Suppliers();
        suppliers.setFullName(suppliers.getFullName());
        suppliers.setEmail(suppliers.getEmail());
        suppliers.setPassword(suppliers.getPassword());
        suppliers.setAddress(suppliers.getAddress());
        return suppliersRepo.save(suppliers);
    }
}
