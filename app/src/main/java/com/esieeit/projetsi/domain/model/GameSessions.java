package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;
import com.esieeit.projetsi.domain.enums.MatchStatus;
import com.esieeit.projetsi.domain.enums.Role;
import com.esieeit.projetsi.domain.exception.ValidationException;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Gère le cycle de vie d'une partie (Workflow).
 */
public class GameSessions {
    private Long id;
    private final Game game;
    private final Player player1;
    private Player player2; // Retrait du final pour permettre l'assignation
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private MatchStatus status;

    // Constructeur 1 : Joueur vs IA
    public GameSessions(Game game, Player player1) {
        Validators.requireNonNull(game, "game");
        Validators.requireNonNull(player1, "player1");
        this.game = game;
        this.player1 = player1;
        // Création d'une IA par défaut
        this.player2 = new Player("AI_Bot", "ai@system.com", Collections.singleton(Role.PLAYER));
        this.startedAt = LocalDateTime.now();
        this.status = MatchStatus.STARTED;
    }

    // Constructeur 2 : Joueur vs Joueur
    public GameSessions(Game game, Player player1, Player player2) {
        this(game, player1); // Appelle le premier constructeur
        Validators.requireNonNull(player2, "player2");
        this.player2 = player2;
    }

    public List<Player> getPlayers() {
        return Arrays.asList(player1, player2);
    }

    // Méthode métier : Démarrer la session
    public void startSession() {
        if (status != MatchStatus.STARTED) {
            throw new ValidationException("La session a déjà progressé au-delà du stade STARTED");
        }
        this.status = MatchStatus.IN_PROGRESS;
    }

    // Méthode métier : Terminer la session
    public void endSession() {
        if (status == MatchStatus.FINISHED || status == MatchStatus.CANCELED) {
            throw new ValidationException("Impossible de terminer une session déjà close");
        }
        this.endedAt = LocalDateTime.now();
        this.status = MatchStatus.FINISHED;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Game getGame() {
        return game;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    // Pour ton test qui utilise setStatus et setEndedAt directement
    public void setStatus(MatchStatus status) {
        this.status = status;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        GameSessions that = (GameSessions) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}