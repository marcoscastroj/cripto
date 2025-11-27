package com.unifacisa.cripto.controller;

import com.unifacisa.cripto.dto.AuthResponseDTO;
import com.unifacisa.cripto.dto.LoginDTO;
import com.unifacisa.cripto.dto.RegisterDTO;
import com.unifacisa.cripto.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Auth", description = "Gerenciamento de autenticação")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@RequestBody RegisterDTO dto) {
        return ResponseEntity.ok(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }

    @PostMapping("/logout")
    public ResponseEntity<AuthResponseDTO> logout() {
        return ResponseEntity.ok(authService.logout());
    }
}
