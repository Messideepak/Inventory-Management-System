package com.example.InventoryManagement.entity;

import com.example.InventoryManagement.core.service.FileService;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Data
@Table(name="supplier")
@SQLRestriction("is_deleted = false")
public class Suppliers {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    @Column(nullable=false,name="full_name")
    private String fullName;
    @Column(nullable=false,name="email")
    private String email;
    @Column(nullable = false,name="password")
    private String password;
    @Column(nullable=false,name="address")
    private String address;
    @CreatedDate
    @Column(nullable = false,name="created_at")
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(nullable = false,name="updated_at")
    private LocalDateTime updatedAt;
    @Column(nullable = false)
    private boolean isDeleted=false;

    @OneToMany(mappedBy = "supplier",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Product> products=  new ArrayList<>();
    @Column(nullable = false)
    private String profilePicture;
    @Column(nullable = false)
    private String role;



}
