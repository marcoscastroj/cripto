package com.unifacisa.cripto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayResponseDTO {
    private String playerMove;
    private String cpuMove;
    private String result;
}
