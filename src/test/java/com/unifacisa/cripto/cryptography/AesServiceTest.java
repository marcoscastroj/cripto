package com.unifacisa.cripto.cryptography;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AesServiceTest {

    private final AesService aesService = new AesService();

    @Test
    void testEncryptAndDecrypt() {
        String original = "Mensagem secreta do jogo";

        byte[] encrypted = aesService.encrypt(original);

        assertNotNull(encrypted);
        assertNotEquals(original, new String(encrypted));

        String decrypted = aesService.decrypt(encrypted);

        assertEquals(original, decrypted);
    }

    @Test
    void testDecryptWrongDataThrowsException() {
        byte[] invalidData = { 0x10, 0x20, 0x30 };

        assertThrows(RuntimeException.class, () -> aesService.decrypt(invalidData));
    }

    @Test
    void testEncryptNotNull() {
        byte[] encrypted = aesService.encrypt("abc");
        assertNotNull(encrypted);
        assertTrue(encrypted.length > 0);
    }
}
