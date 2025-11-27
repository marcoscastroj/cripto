package com.unifacisa.cripto.controller;

import com.unifacisa.cripto.config.SecurityConfig;
import com.unifacisa.cripto.dto.PlayResponseDTO;
import com.unifacisa.cripto.service.GameService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.context.annotation.Bean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GameController.class)
@Import(SecurityConfig.class)
class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GameService gameService;

    @TestConfiguration
    static class GameControllerTestConfig {
        @Bean
        public GameService gameService() {
            return Mockito.mock(GameService.class);
        }
    }

    private PlayResponseDTO mockResponse;

    @BeforeEach
    void setup() {
        mockResponse = new PlayResponseDTO("PEDRA", "TESOURA", "VITORIA");
    }

    @Test
    void testPlayRound() throws Exception {
        Mockito.when(gameService.playRound(eq("pedra")))
                .thenReturn(mockResponse);

        mockMvc.perform(post("/game/play")
                        .param("move", "pedra"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.playerMove").value("PEDRA"))
                .andExpect(jsonPath("$.cpuMove").value("TESOURA"))
                .andExpect(jsonPath("$.result").value("VITORIA"));
    }

    @Test
    void testMD3() throws Exception {
        Mockito.when(gameService.playMD3(any()))
                .thenReturn(new PlayResponseDTO("MD", "MD3", "VITORIA"));

        mockMvc.perform(post("/game/md3")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[\"pedra\", \"papel\", \"tesoura\"]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.playerMove").value("MD"))
                .andExpect(jsonPath("$.cpuMove").value("MD3"))
                .andExpect(jsonPath("$.result").value("VITORIA"));
    }

    @Test
    void testMD5() throws Exception {
        Mockito.when(gameService.playMD5(any()))
                .thenReturn(new PlayResponseDTO("MD", "MD5", "DERROTA"));

        mockMvc.perform(post("/game/md5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[\"pedra\",\"pedra\",\"papel\",\"tesoura\",\"papel\"]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.playerMove").value("MD"))
                .andExpect(jsonPath("$.cpuMove").value("MD5"))
                .andExpect(jsonPath("$.result").value("DERROTA"));
    }
}
