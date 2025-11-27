package com.unifacisa.cripto.enums;

public enum Move {
    PEDRA,
    PAPEL,
    TESOURA;

    public static Move fromString(String value) {
        return Move.valueOf(value.trim().toUpperCase());
    }
}
