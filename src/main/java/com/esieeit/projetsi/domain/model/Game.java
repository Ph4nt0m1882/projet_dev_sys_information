package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;

import java.time.Instant;
import java.util.Objects;

public class Game {
    private Long id;
    private String name;
    private int nbrPlayersMax = 2;
    private int durationMax = -1; // -1 = infinity
    private String description;
    private boolean isActive = true;
    private Instant createdAt;

    public Game(String name, String description) {
        this.createdAt = Instant.now();
        setName(name);
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Validators.requireNonBlank(name, "game.name", 2, 255);
    }

    public int getNbrPlayersMax() {
        return nbrPlayersMax;
    }

    public void setNbrPlayersMax(int nbrPlayersMax) {
        if (nbrPlayersMax < 1)
            throw new IllegalArgumentException("nbrPlayersMax must be at least 1");
        this.nbrPlayersMax = nbrPlayersMax;
    }

    public int getDurationMax() {
        return durationMax;
    }

    public void setDurationMax(int durationMax) {
        this.durationMax = durationMax;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Game game))
            return false;
        return Objects.equals(id, game.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
