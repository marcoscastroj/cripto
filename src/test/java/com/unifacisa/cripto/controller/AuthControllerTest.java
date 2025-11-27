package com.unifacisa.cripto.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.unifacisa.cripto.config.SecurityConfig;
import com.unifacisa.cripto.dto.AuthResponseDTO;
import com.unifacisa.cripto.dto.LoginDTO;
import com.unifacisa.cripto.dto.RegisterDTO;
import com.unifacisa.cripto.service.AuthService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@Import(SecurityConfig.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;

    @TestConfiguration
    static class Config {
        @Bean
        public ObjectMapper objectMapper() {
            return new ObjectMapper();
        }
    }

    @Test
    void testRegister() throws Exception {
        RegisterDTO dto = new RegisterDTO("teste", "123", "Teste UM");
        AuthResponseDTO response = new AuthResponseDTO("Usuário registrado com sucesso!");

        when(authService.register(dto)).thenReturn(response);

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Usuário registrado com sucesso!"));
    }

    @Test
    void testLogin() throws Exception {
        LoginDTO dto = new LoginDTO("teste", "123");
        AuthResponseDTO response = new AuthResponseDTO("Login realizado com sucesso!");

        when(authService.login(dto)).thenReturn(response);

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Login realizado com sucesso!"));
    }

    @Test
    void testLogout() throws Exception {
        AuthResponseDTO response = new AuthResponseDTO("Logout realizado!");

        when(authService.logout()).thenReturn(response);

        mockMvc.perform(post("/auth/logout"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Logout realizado!"));
    }
}
