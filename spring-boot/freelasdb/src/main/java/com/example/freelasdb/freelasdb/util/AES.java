package com.example.freelasdb.freelasdb.util;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AES {
    private static final String ALGORITHM = "AES";

    // Gera uma chave secreta AES de tamanho especificado (128, 192 ou 256 bits)
    public static SecretKey generateSecretKey(int keySize) throws Exception {
        if (keySize != 128 && keySize != 192 && keySize != 256) {
            throw new IllegalArgumentException("Tamanho da chave deve ser 128, 192 ou 256 bits.");
        }

        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(keySize); // Inicializa com tamanho válido
        return keyGen.generateKey();
    }

    // Criptografa dados usando a chave secreta
    public static String encrypt(String data, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    // Descriptografa dados usando a chave secreta
    public static String decrypt(String encryptedData, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decodedBytes = Base64.getDecoder().decode(encryptedData);
        byte[] decryptedBytes = cipher.doFinal(decodedBytes);
        return new String(decryptedBytes);
    }

    // Converte uma string para SecretKey (útil para armazenar chaves como string)
    public static SecretKey getKeyFromString(String keyString) {
        byte[] decodedKey = Base64.getDecoder().decode(keyString);
        return new SecretKeySpec(decodedKey, ALGORITHM);
    }

    // Converte uma SecretKey para string (para armazenar ou transferir)
    public static String getKeyAsString(SecretKey key) {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }
}
