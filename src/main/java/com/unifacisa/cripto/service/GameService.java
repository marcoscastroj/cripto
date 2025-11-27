package com.unifacisa.cripto.service;

import com.unifacisa.cripto.dto.PlayResponseDTO;
import com.unifacisa.cripto.dto.HistoryDTO;
import com.unifacisa.cripto.entity.Match;
import com.unifacisa.cripto.entity.User;
import com.unifacisa.cripto.enums.Move;
import com.unifacisa.cripto.enums.Result;
import com.unifacisa.cripto.repository.MatchRepository;
import com.unifacisa.cripto.repository.UserRepository;
import com.unifacisa.cripto.security.UserSessionService;
import com.unifacisa.cripto.cryptography.AesService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class GameService {

    private final UserRepository userRepository;
    private final MatchRepository matchRepository;
    private final UserSessionService sessionService;
    private final AesService aesService;

    private static final List<Move> MOVES = List.of(Move.PEDRA, Move.PAPEL, Move.TESOURA);

    public GameService(UserRepository userRepository,
                       MatchRepository matchRepository,
                       UserSessionService sessionService,
                       AesService aesService) {
        this.userRepository = userRepository;
        this.matchRepository = matchRepository;
        this.sessionService = sessionService;
        this.aesService = aesService;
    }

    public PlayResponseDTO playRound(String playerMove) {

        if (!sessionService.isLogged())
            throw new RuntimeException("Você precisa estar logado!");

        Move moveEnum = convertMove(playerMove);
        Move cpuMove = randomMove();
        Result result = determineWinner(moveEnum, cpuMove);

        saveMatch(moveEnum, cpuMove, result, "Partida MD1 registrada.");

        return new PlayResponseDTO(
                moveEnum.name(),
                cpuMove.name(),
                result.name()
        );
    }

    public PlayResponseDTO playMD3(List<String> moves) {

        if (!sessionService.isLogged())
            throw new RuntimeException("Você precisa estar logado!");

        if (moves.size() != 3)
            throw new RuntimeException("MD3 exige 3 jogadas!");

        return playBestOf(moves, 2, "MD3");
    }

    public PlayResponseDTO playMD5(List<String> moves) {

        if (!sessionService.isLogged())
            throw new RuntimeException("Você precisa estar logado!");

        if (moves.size() != 5)
            throw new RuntimeException("MD5 exige 5 jogadas!");

        return playBestOf(moves, 3, "MD5");
    }

    private PlayResponseDTO playBestOf(List<String> moves, int winTarget, String modeName) {

        int wins = 0;
        int cpuWins = 0;

        for (String move : moves) {

            Move player = convertMove(move);
            Move cpu = randomMove();
            Result result = determineWinner(player, cpu);

            if (result == Result.VITORIA) wins++;
            if (result == Result.DERROTA) cpuWins++;

            saveMatch(player, cpu, result, "Round de " + modeName);
        }

        String finalResult =
                (wins >= winTarget) ? "VITORIA" :
                        (cpuWins >= winTarget) ? "DERROTA" :
                                "EMPATE";

        return new PlayResponseDTO("MD", modeName, finalResult);
    }

    private void saveMatch(Move playerMove, Move cpuMove, Result result, String note) {

        User user = userRepository.findByUsername(sessionService.getLoggedUser())
                .orElseThrow(() -> new RuntimeException("Usuário da sessão não encontrado!"));

        byte[] encryptedNote = aesService.encrypt(note);

        Match match = Match.builder()
                .user(user)
                .playerMove(playerMove.name())
                .cpuMove(cpuMove.name())
                .result(result.name())
                .encryptedNote(encryptedNote)
                .createdAt(LocalDateTime.now())
                .build();

        matchRepository.save(match);
    }

    public List<HistoryDTO> getHistory() {

        if (!sessionService.isLogged())
            throw new RuntimeException("Você precisa estar logado!");

        User user = userRepository.findByUsername(sessionService.getLoggedUser())
                .orElseThrow(() -> new RuntimeException("Usuário da sessão não encontrado!"));

        List<Match> matches = matchRepository.findByUser(user);

        List<HistoryDTO> list = new ArrayList<>();

        for (Match m : matches) {
            list.add(new HistoryDTO(
                    m.getPlayerMove(),
                    m.getCpuMove(),
                    m.getResult(),
                    m.getCreatedAt()
            ));
        }

        return list;
    }

    protected Move randomMove() {
        Random random = new Random();
        return MOVES.get(random.nextInt(MOVES.size()));
    }

    protected Move convertMove(String move) {
        try {
            return Move.fromString(move);
        } catch (Exception e) {
            throw new RuntimeException("Jogada inválida! Use: pedra / papel / tesoura");
        }
    }

    private Result determineWinner(Move p, Move cpu) {

        if (p == cpu) return Result.EMPATE;

        if (
                (p == Move.PEDRA && cpu == Move.TESOURA) ||
                        (p == Move.PAPEL && cpu == Move.PEDRA) ||
                        (p == Move.TESOURA && cpu == Move.PAPEL)
        ) {
            return Result.VITORIA;
        }

        return Result.DERROTA;
    }
}
