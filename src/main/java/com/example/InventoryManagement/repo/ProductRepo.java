package com.example.InventoryManagement.repo;

import com.example.InventoryManagement.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

    boolean existsByFullName(String fullName);
    Product findByFullName(String fullName);

    Page<Product> findAllByFullNameContainingIgnoreCase(String fullName, Pageable pageable);


    @Query("""
            SELECT u FROM Product u
            WHERE (:keyword IS NULL OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')))
               OR (:keyword IS NULL OR STR(u.id) LIKE (CONCAT('%', :keyword, '%')))
        """)
    Page<Product> searchProduct(String keyword, Pageable pageable);
}
