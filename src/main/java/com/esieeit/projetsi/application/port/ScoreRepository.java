package com.esieeit.projetsi.application.port;

import com.esieeit.projetsi.domain.model.Score;

import java.util.List;
import java.util.Optional;

public interface ScoreRepository {
    Optional<Score> findById(Long id);

    List<Score> findByUserId(Long userId);

    List<Score> findBySessionId(Long sessionId);

    List<Score> getTopScores(int limit);

    Score save(Score score);

    void deleteById(Long id);
}
