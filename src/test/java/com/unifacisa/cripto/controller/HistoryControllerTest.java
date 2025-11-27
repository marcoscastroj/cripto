package com.unifacisa.cripto.controller;

import com.unifacisa.cripto.config.SecurityConfig;
import com.unifacisa.cripto.dto.HistoryDTO;
import com.unifacisa.cripto.service.GameService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HistoryController.class)
@Import(SecurityConfig.class)
class HistoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GameService gameService;

    @TestConfiguration
    static class HistoryTestConfig {
        @Bean
        public GameService gameService() {
            return Mockito.mock(GameService.class);
        }
    }

    @Test
    void testGetHistory() throws Exception {

        List<HistoryDTO> historyList = List.of(
                new HistoryDTO("PEDRA", "TESOURA", "VITORIA", LocalDateTime.now()),
                new HistoryDTO("PAPEL", "PEDRA", "VITORIA", LocalDateTime.now())
        );

        when(gameService.getHistory()).thenReturn(historyList);

        mockMvc.perform(get("/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].playerMove").value("PEDRA"))
                .andExpect(jsonPath("$[0].cpuMove").value("TESOURA"))
                .andExpect(jsonPath("$[0].result").value("VITORIA"))
                .andExpect(jsonPath("$[1].playerMove").value("PAPEL"))
                .andExpect(jsonPath("$[1].cpuMove").value("PEDRA"))
                .andExpect(jsonPath("$[1].result").value("VITORIA"));
    }
}
