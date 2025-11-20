package com.example.InventoryManagement.service;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.core.dto.PaginationDto;
import com.example.InventoryManagement.dto.ListProduct;
import com.example.InventoryManagement.dto.RequestProduct;
import com.example.InventoryManagement.entity.Product;
import com.example.InventoryManagement.exception.DuplicateException;
import com.example.InventoryManagement.mapper.ProductMapper;
import com.example.InventoryManagement.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class ProductServiceImplementation implements ProductInventory {
    private static final Logger log= LoggerFactory.getLogger(ProductServiceImplementation.class);
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private ProductMapper productMapper;
    @Override
    @Transactional
    public ResponseEntity<ApiResponse<?>> saveProduct(RequestProduct requestProduct) {
        boolean existsByFull_name=productRepo.existsByFullName(requestProduct.getFullName());
        if(existsByFull_name){
            log.error("Failed to save product because product already exists");
            throw new DuplicateException("product with this name already exists");
        }
        Product product=productMapper.createProduct(requestProduct);
        ProductRepo productRepo1=productRepo;
        productRepo1.save(product);

        ApiResponse<?>response = new ApiResponse<>(true,"user deleted successfully",200, LocalDateTime.now(),product);
        return ResponseEntity.ok(response);

    }

@Override
    public ResponseEntity<ApiResponse<?>>listProduct(PaginationDto paginationDto) {
    Pageable pageable= PageRequest.of(paginationDto.getPage(),paginationDto.getSize(), Sort.by(Sort.Direction.ASC,"id"));
    Page<Product>product;
    if (paginationDto.getKeyword()!=null&&!paginationDto.getKeyword().trim().isEmpty())
    {
        product=productRepo.searchProduct(paginationDto.getKeyword().trim(),pageable);

    }
    else {
        product=productRepo.findAll(pageable);
    }
    List<ListProduct>listProducts=new ArrayList<>();
    for (Product product1:product) {
        ListProduct listProduct=new ListProduct();
        listProduct.setFull_name(product1.getFullName());
        listProduct.setCategory(product1.getCategory());
        listProduct.setPrice(product1.getPrice());
        listProduct.setQuantity(product1.getQuantity());
        listProducts.add(listProduct);


    }
    ApiResponse<?>apiResponse=new ApiResponse( true,"product listed sucessfully",200, LocalDateTime.now(),listProducts);
    return  ResponseEntity.status(HttpStatus.OK).body(apiResponse);
}
@Override
public ResponseEntity<ApiResponse<?>> deleteProduct(Integer id) {
    return null;
}
    public ResponseEntity<ApiResponse<?>>deleteUser(Integer id)
    {
        Optional<Product> product = productRepo.findById(id);
        if (product.isEmpty())
        {
            throw new RuntimeException("User not found with id:"+id);
        }
        Product product1=product.get();
        product1.setDeleted(true);
        productRepo.save(product1);
        ApiResponse<?>response = new ApiResponse<>(true,"user deleted successfully",200, LocalDateTime.now(),product1);
        return ResponseEntity.ok(response);
    }

}
