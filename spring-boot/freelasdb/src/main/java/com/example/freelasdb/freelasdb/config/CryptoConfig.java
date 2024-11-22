package com.example.freelasdb.freelasdb.config;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Base64;


@Configuration
public class CryptoConfig {

    @Value("${jwt.secret}")
    private String jwtSecret;

    // Configuração para HMAC-SHA256
    @Bean
    public SecretKey hmacSecretKey(@Value("${jwt.secret}") String jwtSecret) {
        byte[] decodedKey = Base64.getDecoder().decode(jwtSecret);
        return new SecretKeySpec(decodedKey, "HmacSHA256");
    }

    // Configuração para AES

    @Bean
    public SecretKey aesSecretKey(@Value("${aes.secret}") String aesSecret) {
    try {
        byte[] decodedKey = Base64.getDecoder().decode(aesSecret);
        if (decodedKey.length != 32) { // AES-256 exige 32 bytes
            throw new IllegalArgumentException("A chave AES deve ter exatamente 32 bytes após a decodificação.");
        }
        return new SecretKeySpec(decodedKey, "AES");
    } catch (IllegalArgumentException e) {
        throw new IllegalArgumentException(
            "Chave AES inválida. Certifique-se de que está codificada em Base64 e tem 32 bytes.", e);
    }
}
}
