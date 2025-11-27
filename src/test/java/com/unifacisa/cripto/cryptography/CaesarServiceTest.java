package com.unifacisa.cripto.cryptography;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaesarServiceTest {

    private final CaesarService service = new CaesarService();

    @Test
    void testEncrypt() {
        String result = service.encrypt("abc");
        assertEquals("def", result);
    }

    @Test
    void testDecrypt() {
        String result = service.decrypt("def");
        assertEquals("abc", result);
    }

    @Test
    void testEncryptDecryptSymmetry() {
        String original = "teste_crypt";
        String encrypted = service.encrypt(original);
        String decrypted = service.decrypt(encrypted);

        assertEquals(original, decrypted);
    }

    @Test
    void testEmptyString() {
        String encrypted = service.encrypt("");
        String decrypted = service.decrypt("");

        assertEquals("", encrypted);
        assertEquals("", decrypted);
    }

    @Test
    void testSpecialCharacters() {
        String original = "123!@#";
        String encrypted = service.encrypt(original);
        String decrypted = service.decrypt(encrypted);

        assertEquals(original, decrypted);
    }
}
