package com.example.freelasdb.freelasdb.util;

import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtProvider {

    private final SecretKey hmacSecretKey;

    @Value("${jwt.expiration}")
    private long jwtExpirationInMs;

    public JwtProvider(SecretKey hmacSecretKey) {
        this.hmacSecretKey = hmacSecretKey; // Injetando a chave do contexto do Spring
    } 

    // Gera um token JWT
    public String generateToken(Authentication authentication) {
        // Obtem os detalhes personalizados do usuário
        com.example.freelasdb.freelasdb.model.CustomUserDetails customUserDetails = 
                (com.example.freelasdb.freelasdb.model.CustomUserDetails) authentication.getPrincipal();

        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

        return Jwts.builder()
                .setSubject(customUserDetails.getUsername()) // Email como sujeito
                .claim("id", customUserDetails.getId()) // ID do usuário
                .claim("cpfCnpj", customUserDetails.getCpfCnpj()) // CPF ou CNPJ
                .claim("role", customUserDetails.getAuthorities().iterator().next().getAuthority()) // Role do usuário
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(hmacSecretKey) // Assina o token com a chave secreta
                .compact();
    }

    // Obtém o username (email) do token
    public String getUsernameFromJWT(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(hmacSecretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject(); // Email é o "subject"
    }

    // Obtém o ID do usuário do token
    public Long getUserIdFromJWT(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(hmacSecretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.get("id", Long.class);
    }

    // Valida o token JWT
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(hmacSecretKey)
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            // Token inválido
            return false;
        }
    }
}
