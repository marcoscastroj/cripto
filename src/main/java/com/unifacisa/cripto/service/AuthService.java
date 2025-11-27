package com.unifacisa.cripto.service;

import com.unifacisa.cripto.dto.AuthResponseDTO;
import com.unifacisa.cripto.dto.LoginDTO;
import com.unifacisa.cripto.dto.RegisterDTO;
import com.unifacisa.cripto.entity.User;
import com.unifacisa.cripto.repository.UserRepository;
import com.unifacisa.cripto.security.HashService;
import com.unifacisa.cripto.cryptography.CaesarService;
import com.unifacisa.cripto.security.UserSessionService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final HashService hashService;
    private final CaesarService caesarService;

    private final UserSessionService sessionService;

    public AuthService(UserRepository userRepository,
                       HashService hashService,
                       CaesarService caesarService,
                       UserSessionService sessionService) {
        this.userRepository = userRepository;
        this.hashService = hashService;
        this.caesarService = caesarService;
        this.sessionService = sessionService;
    }


    public AuthResponseDTO register(RegisterDTO dto) {

        if (userRepository.existsByUsername(dto.getUsername())) {
            return new AuthResponseDTO("Usuário já existe");
        }

        String hashedPassword = hashService.sha256(dto.getPassword());
        String encryptedDisplayName = caesarService.encrypt(dto.getDisplayName());

        User user = User.builder()
                .username(dto.getUsername())
                .passwordHash(hashedPassword)
                .displayName(encryptedDisplayName)
                .build();

        userRepository.save(user);

        return new AuthResponseDTO("Usuário registrado com sucesso!");
    }

    public AuthResponseDTO login(LoginDTO dto) {

        User user = userRepository.findByUsername(dto.getUsername())
                .orElse(null);

        if (user == null)
            return new AuthResponseDTO("Usuário não encontrado");

        String hashedPassword = hashService.sha256(dto.getPassword());

        if (!hashedPassword.equals(user.getPasswordHash()))
            return new AuthResponseDTO("Senha incorreta");

        sessionService.login(dto.getUsername());

        return new AuthResponseDTO("Login realizado com sucesso!");
    }

    public AuthResponseDTO logout() {
        sessionService.logout();
        return new AuthResponseDTO("Logout realizado!");
    }
}
