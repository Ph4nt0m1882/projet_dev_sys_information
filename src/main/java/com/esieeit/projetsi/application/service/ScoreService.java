package com.esieeit.projetsi.application.service;

import com.esieeit.projetsi.application.port.ScoreRepository;
import com.esieeit.projetsi.domain.model.Score;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoreService {

    private final ScoreRepository scoreRepository;

    public ScoreService(ScoreRepository scoreRepository) {
        this.scoreRepository = scoreRepository;
    }

    public List<Score> getTopScores(int limit) {
        return scoreRepository.getTopScores(limit);
    }

    public Score saveScore(Score score) {
        return scoreRepository.save(score);
    }
}
