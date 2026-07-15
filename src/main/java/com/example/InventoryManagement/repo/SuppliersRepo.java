package com.example.InventoryManagement.repo;

import com.example.InventoryManagement.entity.Suppliers;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SuppliersRepo  extends JpaRepository<Suppliers, Integer> {
    boolean existsByEmail(String email);
    Optional<Suppliers> findByEmail(String email);
    boolean existsByFullName(String fullName);
    Page<Suppliers> findAll(Pageable pageable);
    @Query("""
        SELECT u FROM Suppliers u
        WHERE :keyword IS NULL
           OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
      """)
    Page<Suppliers> searchSuppliers(String keyword, Pageable pageable);



}
