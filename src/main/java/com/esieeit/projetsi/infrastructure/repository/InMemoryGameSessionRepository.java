package com.esieeit.projetsi.infrastructure.repository;

import com.esieeit.projetsi.application.port.GameSessionRepository;
import com.esieeit.projetsi.domain.model.GameSession;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryGameSessionRepository implements GameSessionRepository {
    private final Map<Long, GameSession> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public Optional<GameSession> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<GameSession> findByGameId(Long gameId) {
        return store.values().stream()
                .filter(s -> s.getGameId().equals(gameId))
                .collect(Collectors.toList());
    }

    @Override
    public GameSession save(GameSession session) {
        if (session.getId() == null) {
            session.setId(sequence.getAndIncrement());
        }
        store.put(session.getId(), session);
        return session;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
