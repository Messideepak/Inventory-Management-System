package com.example.InventoryManagement.service;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.core.dto.EmailTemplateService;
import com.example.InventoryManagement.core.dto.PaginationDto;
import com.example.InventoryManagement.core.service.FileService;
import com.example.InventoryManagement.dto.DeleteSupplier;
import com.example.InventoryManagement.dto.ListSuppliers;
import com.example.InventoryManagement.dto.RequestSuppliers;
import com.example.InventoryManagement.entity.Product;
import com.example.InventoryManagement.entity.Suppliers;
import com.example.InventoryManagement.exception.DuplicateException;
import com.example.InventoryManagement.exception.handler.FileSizeExceededException;
import com.example.InventoryManagement.mapper.ProductMapper;
import com.example.InventoryManagement.mapper.SupplierMapper;
import com.example.InventoryManagement.repo.ProductRepo;
import com.example.InventoryManagement.repo.SuppliersRepo;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImp implements SupplierInventory {

    private static final Logger log = LoggerFactory.getLogger(SupplierServiceImp.class);
    @Autowired
    private SuppliersRepo supplierRepo;
    @Autowired
    private SupplierMapper supplierMapper;
    @Autowired
    private EmailTemplateService emailTemplateService;
    @Autowired
    private FileService fileService;

    @Override
    @Transactional
    @CacheEvict(value="users",allEntries = true)
    public ApiResponse<?> saveSuppliers(RequestSuppliers requestSuppliers, MultipartFile profilePicture) {

        boolean existsByEmail = supplierRepo.existsByFullName(requestSuppliers.getEmail());
        if (existsByEmail) {
            log.error("Failed to save Suppliers because product already exists");
            throw new DuplicateException("Suppliers with this email already exists");
        }
        Suppliers suppliers = supplierMapper.createUser(requestSuppliers);
        if (profilePicture != null&&!profilePicture.isEmpty()) {
            long maxSize= 10*1024*1024;
            if (profilePicture.getSize()>maxSize){
                throw new FileSizeExceededException("File size is larger than "+maxSize);
            }
            String fileName=fileService.uploadFile(profilePicture);
            suppliers.setProfilePicture(fileName);
        }
        supplierRepo.save(suppliers);

        emailTemplateService.sendWelcomeMail(suppliers);



      return new ApiResponse<>(true, "Supplier created successfully", 200, LocalDateTime.now());

    }

    @Override
    @Transactional
    @Cacheable(
            value = "users",
            key = "#paginationDto.page + '-' + #paginationDto.size + '-' + (#paginationDto.keyword != null ? #paginationDto.keyword : '')"
    )
    public ApiResponse<?> listSupplier(PaginationDto paginationDto) {
        Pageable pageable = PageRequest.of(paginationDto.getPage(), paginationDto.getSize(), Sort.by(Sort.Direction.ASC, "id"));
        Page<Suppliers> suppliers;
        if (paginationDto.getKeyword() != null && !paginationDto.getKeyword().trim().isEmpty()) {
            suppliers = supplierRepo.searchSuppliers(paginationDto.getKeyword().trim(), pageable);
        } else {
            suppliers = supplierRepo.findAll(pageable);
        }
        List<ListSuppliers> listSuppliers = supplierMapper.listSupplier(suppliers);

         return new ApiResponse<>(true, "Suppliers listed successfully", 200, LocalDateTime.now(), listSuppliers);

    }


    @Override
    @Transactional
    @CacheEvict(value="users",allEntries = true)
    public ApiResponse<?> deleteSuppliers(DeleteSupplier deleteSupplier) {
        Optional<Suppliers> suppliers = supplierRepo.findById(deleteSupplier.getId());
        if (suppliers.isEmpty()) {

            throw new RuntimeException("User not found with this id");
        }
        Suppliers supplier = supplierMapper.deleteSuppliers(suppliers.get());
        supplierRepo.delete(supplier);
          return new ApiResponse<>(true, "Supplier deleted successfully", 200, LocalDateTime.now(), supplier);

    }


}