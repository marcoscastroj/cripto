package com.unifacisa.cripto.controller;

import com.unifacisa.cripto.dto.PlayResponseDTO;
import com.unifacisa.cripto.service.GameService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Game", description = "Operações do jogo Pedra-Papel-Tesoura")
@RestController
@RequestMapping("/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @Operation(
            summary = "Jogar 1 rodada",
            description = "Executa a lógica MD1 e salva no histórico"
    )
    @PostMapping("/play")
    public ResponseEntity<PlayResponseDTO> play(@RequestParam String move) {
        return ResponseEntity.ok(gameService.playRound(move));
    }

    @Operation(
            summary = "Jogar Melhor de 3 rodadas",
            description = "Executa a lógica MD3 e salva no histórico"
    )
    @PostMapping("/md3")
    public ResponseEntity<PlayResponseDTO> playMD3(@RequestBody List<String> moves) {
        return ResponseEntity.ok(gameService.playMD3(moves));
    }

    @Operation(
            summary = "Jogar Melhor de  5 rodadas",
            description = "Executa a lógica MD5 e salva no histórico"
    )
    @PostMapping("/md5")
    public ResponseEntity<PlayResponseDTO> playMD5(@RequestBody List<String> moves) {
        return ResponseEntity.ok(gameService.playMD5(moves));
    }
}
