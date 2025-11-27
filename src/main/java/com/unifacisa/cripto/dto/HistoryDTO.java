package com.unifacisa.cripto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HistoryDTO {
    private String playerMove;
    private String cpuMove;
    private String result;
    private LocalDateTime createdAt;
}
