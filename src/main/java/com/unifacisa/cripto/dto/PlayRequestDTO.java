package com.unifacisa.cripto.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlayRequestDTO {

    @NotBlank(message = "A jogada é obrigatória.")
    private String move;
}
