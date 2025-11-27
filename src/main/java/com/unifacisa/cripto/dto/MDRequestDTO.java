package com.unifacisa.cripto.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MDRequestDTO {

    @NotBlank(message = "A jogada inicial é obrigatória.")
    private String firstMove;

    // adaptar para rodadas subsequentes depois
}
