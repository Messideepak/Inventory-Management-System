package com.example.InventoryManagement.core.security;

import com.example.InventoryManagement.entity.Suppliers;
import com.example.InventoryManagement.repo.SuppliersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Primary
public class CustomUserDetailService implements UserDetailsService {
    @Autowired
    private SuppliersRepo suppliersRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Suppliers suppliers = suppliersRepo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(suppliers.getEmail())
                .password(suppliers.getPassword())
                .authorities("ROLE_" + suppliers.getRole())
                .build();
    }
}
