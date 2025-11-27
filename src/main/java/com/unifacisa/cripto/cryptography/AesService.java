package com.unifacisa.cripto.cryptography;

import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

@Service
public class AesService {

    private static final String KEY = "1234567890123456"; // 16 chars = 128 bits

    public byte[] encrypt(String text) {
        try {
            SecretKeySpec key = new SecretKeySpec(KEY.getBytes(), "AES");

            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);

            return cipher.doFinal(text.getBytes());
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criptografar com AES", e);
        }
    }

    public String decrypt(byte[] encryptedData) {
        try {
            SecretKeySpec key = new SecretKeySpec(KEY.getBytes(), "AES");

            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);

            return new String(cipher.doFinal(encryptedData));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao descriptografar com AES", e);
        }
    }
}
