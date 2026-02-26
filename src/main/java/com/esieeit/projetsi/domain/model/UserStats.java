package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;

import java.time.Instant;
import java.util.Objects;

public class UserStats {
    private Long id;
    private Long userId;
    private int totalLogins = 0;
    private int totalGamesPlayed = 0;
    private int totalWins = 0;
    private int totalLosses = 0;
    private int totalScore = 0;
    private Instant updatedAt;

    public UserStats(Long userId) {
        setUserId(userId);
        this.updatedAt = Instant.now();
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
        Validators.requireNonNull(userId, "userStats.userId");
        this.userId = userId;
    }

    public int getTotalLogins() {
        return totalLogins;
    }

    public void setTotalLogins(int totalLogins) {
        this.totalLogins = totalLogins;
    }

    public void incrementLogins() {
        this.totalLogins++;
        updateTimestamp();
    }

    public int getTotalGamesPlayed() {
        return totalGamesPlayed;
    }

    public void setTotalGamesPlayed(int totalGamesPlayed) {
        this.totalGamesPlayed = totalGamesPlayed;
    }

    public void incrementGamesPlayed() {
        this.totalGamesPlayed++;
        updateTimestamp();
    }

    public int getTotalWins() {
        return totalWins;
    }

    public void setTotalWins(int totalWins) {
        this.totalWins = totalWins;
    }

    public void incrementWins() {
        this.totalWins++;
        updateTimestamp();
    }

    public int getTotalLosses() {
        return totalLosses;
    }

    public void setTotalLosses(int totalLosses) {
        this.totalLosses = totalLosses;
    }

    public void incrementLosses() {
        this.totalLosses++;
        updateTimestamp();
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public void addScore(int scoreToAdd) {
        this.totalScore += scoreToAdd;
        updateTimestamp();
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    private void updateTimestamp() {
        this.updatedAt = Instant.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof UserStats that))
            return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
