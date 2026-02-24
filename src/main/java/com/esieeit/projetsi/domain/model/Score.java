package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;

import java.time.Instant;
import java.util.Objects;

public class Score {
    private Long id;
    private Long userId;
    private Long sessionId;
    private Integer score;
    private Instant achievedAt;

    public Score(Long userId, Long sessionId, Integer score) {
        setUserId(userId);
        setSessionId(sessionId);
        this.score = score;
        this.achievedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        Validators.requireNonNull(userId, "score.userId");
        this.userId = userId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        Validators.requireNonNull(sessionId, "score.sessionId");
        this.sessionId = sessionId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Instant getAchievedAt() {
        return achievedAt;
    }

    public void setAchievedAt(Instant achievedAt) {
        this.achievedAt = achievedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Score score1))
            return false;
        return Objects.equals(id, score1.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
