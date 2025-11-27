package com.unifacisa.cripto.cryptography;

import org.springframework.stereotype.Service;

@Service
public class CaesarService {

    private static final int SHIFT = 3;

    public String encrypt(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append((char) (c + SHIFT));
        }
        return sb.toString();
    }

    public String decrypt(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append((char) (c - SHIFT));
        }
        return sb.toString();
    }
}
