package com.esieeit.projetsi.infrastructure.repository;

import com.esieeit.projetsi.application.port.ScoreRepository;
import com.esieeit.projetsi.domain.model.Score;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryScoreRepository implements ScoreRepository {
    private final Map<Long, Score> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public Optional<Score> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Score> findByUserId(Long userId) {
        return store.values().stream()
                .filter(s -> s.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Score> findBySessionId(Long sessionId) {
        return store.values().stream()
                .filter(s -> s.getSessionId().equals(sessionId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Score> getTopScores(int limit) {
        return store.values().stream()
                .sorted(Comparator.comparing(Score::getScore).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    @Override
    public Score save(Score score) {
        if (score.getId() == null) {
            score.setId(sequence.getAndIncrement());
        }
        store.put(score.getId(), score);
        return score;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
