package com.unifacisa.cripto.service;

import com.unifacisa.cripto.dto.AuthResponseDTO;
import com.unifacisa.cripto.dto.LoginDTO;
import com.unifacisa.cripto.dto.RegisterDTO;
import com.unifacisa.cripto.entity.User;
import com.unifacisa.cripto.repository.UserRepository;
import com.unifacisa.cripto.security.HashService;
import com.unifacisa.cripto.cryptography.CaesarService;
import com.unifacisa.cripto.security.UserSessionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private HashService hashService;

    @Mock
    private CaesarService caesarService;

    @Mock
    private UserSessionService sessionService;

    @InjectMocks
    private AuthService authService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegister_UserAlreadyExists() {
        RegisterDTO dto = new RegisterDTO("teste", "123", "teste um");

        when(userRepository.existsByUsername("teste")).thenReturn(true);

        AuthResponseDTO response = authService.register(dto);

        assertEquals("Usuário já existe", response.getMessage());
        verify(userRepository, never()).save(any());
    }

    @Test
    void testRegister_Success() {
        RegisterDTO dto = new RegisterDTO("teste", "123", "Teste");

        when(userRepository.existsByUsername("teste")).thenReturn(false);
        when(hashService.sha256("123")).thenReturn("hashed123");
        when(caesarService.encrypt("Teste")).thenReturn("encryptedName");

        AuthResponseDTO response = authService.register(dto);

        assertEquals("Usuário registrado com sucesso!", response.getMessage());

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());

        User savedUser = captor.getValue();

        assertEquals("teste", savedUser.getUsername());
        assertEquals("hashed123", savedUser.getPasswordHash());
        assertEquals("encryptedName", savedUser.getDisplayName());
    }

    @Test
    void testLogin_UserNotFound() {
        LoginDTO dto = new LoginDTO("teste", "123");

        when(userRepository.findByUsername("teste")).thenReturn(Optional.empty());

        AuthResponseDTO response = authService.login(dto);

        assertEquals("Usuário não encontrado", response.getMessage());
        verify(sessionService, never()).login(any());
    }

    @Test
    void testLogin_WrongPassword() {
        LoginDTO dto = new LoginDTO("teste", "123");

        User user = User.builder()
                .username("teste")
                .passwordHash("hashCorreto")
                .build();

        when(userRepository.findByUsername("teste")).thenReturn(Optional.of(user));
        when(hashService.sha256("123")).thenReturn("hashErrado");

        AuthResponseDTO response = authService.login(dto);

        assertEquals("Senha incorreta", response.getMessage());
        verify(sessionService, never()).login(any());
    }

    @Test
    void testLogin_Success() {
        LoginDTO dto = new LoginDTO("teste", "123");

        User user = User.builder()
                .username("teste")
                .passwordHash("hashed123")
                .build();

        when(userRepository.findByUsername("teste")).thenReturn(Optional.of(user));
        when(hashService.sha256("123")).thenReturn("hashed123");

        AuthResponseDTO response = authService.login(dto);

        assertEquals("Login realizado com sucesso!", response.getMessage());
        verify(sessionService).login("teste");
    }

    @Test
    void testLogout() {
        AuthResponseDTO response = authService.logout();

        assertEquals("Logout realizado!", response.getMessage());
        verify(sessionService).logout();
    }
}
