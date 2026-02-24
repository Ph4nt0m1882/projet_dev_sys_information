package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.enums.SessionStatus;
import com.esieeit.projetsi.domain.validation.Validators;

import java.time.Instant;
import java.util.Objects;

public class GameSession {
    private Long id;
    private Long gameId;
    private Instant startedAt;
    private Instant endedAt;
    private boolean aiOpponent = false;
    private SessionStatus status = SessionStatus.NOT_STARTED;

    public GameSession(Long gameId) {
        setGameId(gameId);
        this.startedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        Validators.requireNonNull(gameId, "gameSession.gameId");
        this.gameId = gameId;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(Instant startedAt) {
        this.startedAt = startedAt;
    }

    public Instant getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(Instant endedAt) {
        this.endedAt = endedAt;
    }

    public boolean isAiOpponent() {
        return aiOpponent;
    }

    public void setAiOpponent(boolean aiOpponent) {
        this.aiOpponent = aiOpponent;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public void setStatus(SessionStatus status) {
        Validators.requireNonNull(status, "gameSession.status");
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof GameSession that))
            return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
