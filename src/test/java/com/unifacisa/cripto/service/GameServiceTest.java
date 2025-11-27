package com.unifacisa.cripto.service;

import com.unifacisa.cripto.cryptography.AesService;
import com.unifacisa.cripto.dto.HistoryDTO;
import com.unifacisa.cripto.dto.PlayResponseDTO;
import com.unifacisa.cripto.entity.Match;
import com.unifacisa.cripto.entity.User;
import com.unifacisa.cripto.enums.Move;
import com.unifacisa.cripto.repository.MatchRepository;
import com.unifacisa.cripto.repository.UserRepository;
import com.unifacisa.cripto.security.UserSessionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private MatchRepository matchRepository;
    @Mock private UserSessionService sessionService;
    @Mock private AesService aesService;

    @InjectMocks
    private GameService gameService;

    private User user;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        user = User.builder()
                .id(1)
                .username("teste")
                .build();
    }

    @Test
    void testPlayRound_NotLogged_Throws() {
        when(sessionService.isLogged()).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> gameService.playRound("pedra"));

        assertEquals("Você precisa estar logado!", ex.getMessage());
    }

    @Test
    void testPlayRound_Success() {
        when(sessionService.isLogged()).thenReturn(true);
        when(sessionService.getLoggedUser()).thenReturn("teste");
        when(userRepository.findByUsername("teste"))
                .thenReturn(Optional.of(user));
        when(aesService.encrypt(anyString())).thenReturn("ENC".getBytes());

        GameService spyService = Mockito.spy(gameService);
        doReturn(Move.TESOURA).when(spyService).randomMove();

        PlayResponseDTO response = spyService.playRound("pedra");

        assertEquals("PEDRA", response.getPlayerMove());
        assertEquals("TESOURA", response.getCpuMove());
        assertEquals("VITORIA", response.getResult());

        verify(matchRepository).save(any(Match.class));
    }

    @Test
    void testPlayMD3_InvalidSize() {
        when(sessionService.isLogged()).thenReturn(true);

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> gameService.playMD3(List.of("pedra", "papel"))
        );

        assertEquals("MD3 exige 3 jogadas!", ex.getMessage());
    }

    @Test
    void testPlayMD3_Success() {
        when(sessionService.isLogged()).thenReturn(true);
        when(sessionService.getLoggedUser()).thenReturn("teste");
        when(userRepository.findByUsername("teste"))
                .thenReturn(Optional.of(user));
        when(aesService.encrypt(anyString())).thenReturn("OK".getBytes());

        GameService spyService = Mockito.spy(gameService);

        doReturn(Move.TESOURA, Move.PEDRA, Move.PEDRA)
                .when(spyService).randomMove();

        PlayResponseDTO response = spyService.playMD3(
                List.of("pedra", "papel", "tesoura")
        );

        assertEquals("MD", response.getPlayerMove());
        assertEquals("MD3", response.getCpuMove());
        assertEquals("VITORIA", response.getResult());

        verify(matchRepository, times(3)).save(any(Match.class));
    }

    @Test
    void testPlayMD5_InvalidSize() {
        when(sessionService.isLogged()).thenReturn(true);

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> gameService.playMD5(List.of("p", "p"))
        );

        assertEquals("MD5 exige 5 jogadas!", ex.getMessage());
    }

    @Test
    void testPlayMD5_Success() {
        when(sessionService.isLogged()).thenReturn(true);
        when(sessionService.getLoggedUser()).thenReturn("teste");
        when(userRepository.findByUsername("teste"))
                .thenReturn(Optional.of(user));
        when(aesService.encrypt(anyString())).thenReturn("X".getBytes());

        GameService spyService = Mockito.spy(gameService);

        doReturn(Move.TESOURA, Move.TESOURA, Move.TESOURA, Move.PAPEL, Move.PAPEL)
                .when(spyService).randomMove();

        PlayResponseDTO response = spyService.playMD5(
                List.of("pedra", "pedra", "pedra", "tesoura", "tesoura")
        );

        assertEquals("MD", response.getPlayerMove());
        assertEquals("MD5", response.getCpuMove());
        assertEquals("VITORIA", response.getResult());

        verify(matchRepository, times(5)).save(any(Match.class));
    }

    @Test
    void testGetHistory_NotLogged_Throws() {
        when(sessionService.isLogged()).thenReturn(false);

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> gameService.getHistory()
        );

        assertEquals("Você precisa estar logado!", ex.getMessage());
    }

    @Test
    void testGetHistory_ReturnsList() {
        when(sessionService.isLogged()).thenReturn(true);
        when(sessionService.getLoggedUser()).thenReturn("teste");
        when(userRepository.findByUsername("teste"))
                .thenReturn(Optional.of(user));

        Match m1 = Match.builder()
                .playerMove("PEDRA")
                .cpuMove("TESOURA")
                .result("VITORIA")
                .createdAt(LocalDateTime.now())
                .build();

        when(matchRepository.findByUser(user))
                .thenReturn(List.of(m1));

        List<HistoryDTO> list = gameService.getHistory();

        assertEquals(1, list.size());
        assertEquals("PEDRA", list.get(0).getPlayerMove());
        assertEquals("TESOURA", list.get(0).getCpuMove());
        assertEquals("VITORIA", list.get(0).getResult());
    }
}
