package com.example.InventoryManagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Data
@Table(name="product")
@SQLRestriction("is_deleted = false")

public class Product {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;
    @Column(nullable=false,name="category")
    private String category;
    @Column(nullable=false,name="full_name")
    private String fullName;
    @Column(name="price",nullable = false)
    private Double price;
    @Column(name="quantity",nullable = false)
    private Integer quantity;
@ManyToOne(optional = false)
@JoinColumn(name="supplier_id",nullable = false)
private Suppliers supplier;

    @CreatedDate
    @Column(nullable = false,name="created_at")
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name="updated_at",nullable = false)
    private LocalDateTime updatedAt;
    @Column(nullable = false)
    private boolean isDeleted=false;

}
