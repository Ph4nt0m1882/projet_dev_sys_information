package com.esieeit.projetsi.application.port;

import com.esieeit.projetsi.domain.model.Game;

import java.util.List;
import java.util.Optional;

public interface GameRepository {
    Optional<Game> findById(Long id);

    List<Game> findAll();

    List<Game> findAllActive();

    Game save(Game game);

    void deleteById(Long id);
}
