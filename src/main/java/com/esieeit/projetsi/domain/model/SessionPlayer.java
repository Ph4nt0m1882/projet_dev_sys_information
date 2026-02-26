package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;

import java.time.Instant;
import java.util.Objects;

public class SessionPlayer {
    private Long sessionId;
    private Long playerId;
    private Instant joinedAt;
    private int scoreTemp = 0;
    private boolean isWinner = false;

    public SessionPlayer(Long sessionId, Long playerId) {
        setSessionId(sessionId);
        setPlayerId(playerId);
        this.joinedAt = Instant.now();
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        Validators.requireNonNull(sessionId, "sessionPlayer.sessionId");
        this.sessionId = sessionId;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        Validators.requireNonNull(playerId, "sessionPlayer.playerId");
        this.playerId = playerId;
    }

    public Instant getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(Instant joinedAt) {
        this.joinedAt = joinedAt;
    }

    public int getScoreTemp() {
        return scoreTemp;
    }

    public void setScoreTemp(int scoreTemp) {
        this.scoreTemp = scoreTemp;
    }

    public boolean isWinner() {
        return isWinner;
    }

    public void setWinner(boolean winner) {
        isWinner = winner;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof SessionPlayer that))
            return false;
        return Objects.equals(sessionId, that.sessionId) &&
                Objects.equals(playerId, that.playerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sessionId, playerId);
    }
}
