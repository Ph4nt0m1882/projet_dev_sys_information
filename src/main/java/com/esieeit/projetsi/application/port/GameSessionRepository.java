package com.esieeit.projetsi.application.port;

import com.esieeit.projetsi.domain.model.GameSession;

import java.util.List;
import java.util.Optional;

public interface GameSessionRepository {
    Optional<GameSession> findById(Long id);

    List<GameSession> findByGameId(Long gameId);

    GameSession save(GameSession session);

    void deleteById(Long id);
}
