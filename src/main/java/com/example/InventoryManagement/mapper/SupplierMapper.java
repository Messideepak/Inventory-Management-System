package com.example.InventoryManagement.mapper;

import com.example.InventoryManagement.dto.ListSuppliers;
import com.example.InventoryManagement.dto.RequestSuppliers;
import com.example.InventoryManagement.entity.Suppliers;
import com.example.InventoryManagement.repo.SuppliersRepo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class SupplierMapper {
    @Autowired
    private PasswordEncoder passwordEncoder;
    public Suppliers createUser(RequestSuppliers requestSuppliers) {
        Suppliers suppliers = new Suppliers();
        suppliers.setFullName(requestSuppliers.getFullName());
        suppliers.setEmail(requestSuppliers.getEmail());
        suppliers.setAddress(requestSuppliers.getAddress());
       // suppliers.setPassword(requestSuppliers.getPassword());
        suppliers.setPassword(passwordEncoder.encode(requestSuppliers.getPassword()));
        suppliers.setRole("USER");
        return suppliers;
    }

    
    public abstract ListSuppliers listSuppliers(Suppliers suppliers);
    public List<ListSuppliers> listSupplier(Page<Suppliers> suppliers){
        return suppliers.getContent().stream().map(this::listSuppliers).collect(Collectors.toList());
    }

    public Suppliers deleteSuppliers(Suppliers suppliers)
    {
        suppliers.setDeleted(true);
        return suppliers;
    }


}
