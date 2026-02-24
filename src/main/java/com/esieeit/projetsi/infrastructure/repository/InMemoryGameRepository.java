package com.esieeit.projetsi.infrastructure.repository;

import com.esieeit.projetsi.application.port.GameRepository;
import com.esieeit.projetsi.domain.model.Game;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryGameRepository implements GameRepository {
    private final Map<Long, Game> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public InMemoryGameRepository() {
        // Init some dummy games
        Game pong = new Game("Pong", "Classic Pong Match");
        pong.setId(sequence.getAndIncrement());
        store.put(pong.getId(), pong);
    }

    @Override
    public Optional<Game> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Game> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Game> findAllActive() {
        return store.values().stream().filter(Game::isActive).collect(Collectors.toList());
    }

    @Override
    public Game save(Game game) {
        if (game.getId() == null) {
            game.setId(sequence.getAndIncrement());
        }
        store.put(game.getId(), game);
        return game;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
