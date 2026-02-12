package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entité Game (équivalent au Project du TP).
 */
public class Game {
    private Long id; // Pas de final ici, l'ID sera injecté plus tard par la DB
    private String name;
    private String description;
    private final LocalDateTime createdAt; // Reste final car la date de création ne change pas
    private LocalDateTime updatedAt;
    private final Player creator; // Reste final car le créateur d'un jeu ne change généralement pas

    public Game(String name, String description, Player creator) {
        this.id = null;
        setName(name);
        setDescription(description);
        Validators.requireNonNull(creator, "game.creator");
        this.creator = creator;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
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
        // Validation technique 3..100 caractères
        this.name = Validators.requireNonBlank(name, "game.name", 3, 100);
        this.updatedAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null) {
            this.description = null;
            return;
        }
        String d = description.trim(); // Corrigé : String avec majuscule
        if (d.isEmpty()) {
            this.description = null;
            return;
        }
        // Validation de taille 10..500
        this.description = Validators.requireSize(d, "game.description", 10, 500);
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Player getCreator() {
        return creator;
    }

    @Override
    public String toString() {
        return "Game{id=" + id + ", name='" + name + "', creator=" + creator.getUsername() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Game game = (Game) o;
        return Objects.equals(id, game.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}