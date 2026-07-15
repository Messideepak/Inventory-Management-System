package com.example.InventoryManagement.core.security;

import com.example.InventoryManagement.entity.Suppliers;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String secretKey;


    private Key getKey()
    {
        byte[]keyBytes= Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    private SecretKey getSigningKey()
    {
        byte[] keyBytes= Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    public String generateAccessToken(Suppliers suppliers)
    {
        return Jwts.builder()
                .claim("id",suppliers.getId())
                .claim("role",suppliers.getRole())
                .subject(suppliers.getEmail())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() +1000*60*60*24))
                .signWith(getKey())
                .compact();

    }
    public String generateRefreshToken(Suppliers suppliers)
    {
        return Jwts.builder()
                .claim("id",suppliers.getId())
                .claim("role",suppliers.getRole())
                .subject(suppliers.getEmail())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() +1000*60*60*24*2))
                .signWith(getKey())
                .compact();
    }
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    public boolean validateAccessToken(String token,String email) {
        try{
            final String tokenUsername=extractEmail(token);
            return(tokenUsername.equals(email))&&!isTokenExpired(token);
        }
        catch(JwtException|IllegalArgumentException e){
            return false;
        }
    }
    public boolean validateRefreshToken(String token,String email) {
        try{
            final String tokenUsername=extractEmail(token);
            return(tokenUsername.equals(email))&&!isTokenExpired(token);
        }
        catch(JwtException|IllegalArgumentException e){
            return false;
        }
    }
}
