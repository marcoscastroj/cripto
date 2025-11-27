package com.unifacisa.cripto.controller;

import com.unifacisa.cripto.dto.HistoryDTO;
import com.unifacisa.cripto.service.GameService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "User", description = "Operações com usuários")
@RestController
@RequestMapping("/history")
public class HistoryController {

    private final GameService gameService;

    public HistoryController(GameService gameService) {
        this.gameService = gameService;
    }

    @Operation(
            summary = "Lista Histórico de partidas",
            description = "GET Para historico de partidas jogadas"
    )
    @GetMapping
    public ResponseEntity<List<HistoryDTO>> getHistory() {
        return ResponseEntity.ok(gameService.getHistory());
    }
}
