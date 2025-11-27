package com.unifacisa.cripto.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashServiceTest {

    private final HashService hashService = new HashService();

    @Test
    void testSha256Deterministic() {
        String input = "senha123";

        String hash1 = hashService.sha256(input);
        String hash2 = hashService.sha256(input);

        assertNotNull(hash1);
        assertEquals(hash1, hash2);
    }

    @Test
    void testSha256DifferentInputsProduceDifferentHashes() {
        String h1 = hashService.sha256("abc");
        String h2 = hashService.sha256("abcd");

        assertNotEquals(h1, h2);
    }

    @Test
    void testSha256HashLength() {
        String hash = hashService.sha256("teste");

        assertEquals(64, hash.length());
    }

    @Test
    void testSha256NotPlainText() {
        String input = "password";
        String hash = hashService.sha256(input);

        assertNotEquals(input, hash);
    }
}
