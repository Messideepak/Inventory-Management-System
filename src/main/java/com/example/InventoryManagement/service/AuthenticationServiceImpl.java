package com.example.InventoryManagement.service;

import com.example.InventoryManagement.core.dto.ApiResponse;
import com.example.InventoryManagement.core.security.JwtService;
import com.example.InventoryManagement.dto.AuthenticationResponse;
import com.example.InventoryManagement.dto.LoginRequest;
import com.example.InventoryManagement.entity.Suppliers;
import com.example.InventoryManagement.exception.handler.InvalidTokenException;
import com.example.InventoryManagement.exception.handler.NotFoundException;
import com.example.InventoryManagement.repo.SuppliersRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.InvalidCsrfTokenException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private static final Logger log = LoggerFactory.getLogger(AuthenticationServiceImpl.class);
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private SuppliersRepo suppliersRepo;
    @Autowired
    private JwtService jwtService;


    @Override
    public ApiResponse<?> authenticate(LoginRequest loginRequest) {
        Optional<Suppliers>suppliers=suppliersRepo.findByEmail(loginRequest.getEmail());
        if (suppliers.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        try{
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );
            String accessToken = jwtService.generateAccessToken(suppliers.get());
            String refreshToken = jwtService.generateRefreshToken(suppliers.get());

            AuthenticationResponse authenticationResponse = new AuthenticationResponse();
            authenticationResponse.setAccessToken(accessToken);
            authenticationResponse.setRefreshToken(refreshToken);


            return new ApiResponse<>(true,"loggedin successful",200, LocalDateTime.now(),authenticationResponse);
        } catch (Exception e) {
            throw new BadCredentialsException("Invalid email and password");
        }
    }
    @Override
    public ApiResponse<?> refreshToken(HttpServletRequest request, HttpServletResponse response){
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            throw new InvalidTokenException("Failed to find refresh token.Please log in again");
        }
        String refreshTokenInHeader = authHeader.substring(7);
        Optional<Suppliers>suppliers=suppliersRepo.findByEmail(jwtService.extractEmail(refreshTokenInHeader));
        if (suppliers.isEmpty()) {
            throw new NotFoundException("User not found");
        }
        boolean isRefreshTokenValid= jwtService.validateRefreshToken(refreshTokenInHeader,suppliers.get().getEmail());
        if (isRefreshTokenValid) {
            String accessToken = jwtService.generateAccessToken(suppliers.get());
            String refreshToken = jwtService.generateRefreshToken(suppliers.get());
            AuthenticationResponse authenticationResponse = new AuthenticationResponse();
            authenticationResponse.setAccessToken(accessToken);
            authenticationResponse.setRefreshToken(refreshToken);
            return new ApiResponse<>(true,"loggedin successful",200, LocalDateTime.now(),authenticationResponse);
        }
        throw new InvalidTokenException("Invalid refresh token");
    }


}
