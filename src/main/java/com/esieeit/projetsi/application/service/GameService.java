package com.esieeit.projetsi.application.service;

import com.esieeit.projetsi.application.port.GameRepository;
import com.esieeit.projetsi.domain.model.Game;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> getActiveGames() {
        return gameRepository.findAllActive();
    }
}
