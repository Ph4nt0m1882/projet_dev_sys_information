package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;
import com.esieeit.projetsi.domain.enums.Role;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Entité Score représentant le résultat d'une partie (équivalent au Comment du TP).
 */
public class Score {
    private Long id;
    private final Game game;
    private final Player player1;
    private Player player2; 
    private final int point1;
    private final int point2;
    private final LocalDateTime achievedAt;

    // Constructeur Joueur vs IA
    public Score(Game game, Player player, int points1, int points2) {
        Validators.requireNonNull(game, "score.game");
        Validators.requireNonNull(player, "score.player1");
        this.game = game;
        this.player1 = player;
        // Initialisation correcte de l'IA par défaut
        this.player2 = new Player("AI_Opponent", "ai@system.local", Collections.singleton(Role.PLAYER));
        this.point1 = points1;
        this.point2 = points2;
        this.achievedAt = LocalDateTime.now();
    }

    // Constructeur Joueur vs Joueur (Surcharge)
    public Score(Game game, Player player1, Player player2, int points1, int points2) {
        this(game, player1, points1, points2); // Appelle le premier constructeur
        Validators.requireNonNull(player2, "score.player2");
        this.player2 = player2;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Game getGame() { return game; }

    // Surcharge de méthode pour remplacer le paramètre par défaut
    public List<Player> getPlayers() {
        return Arrays.asList(player1, player2);
    }

    public List<Player> getPlayers(int number) {
        if (number == 1) return Collections.singletonList(player1);
        if (number == 2) return Collections.singletonList(player2);
        throw new IllegalArgumentException("Le numéro du joueur doit être 1 ou 2");
    }

    public List<Integer> getPoints() {
        return Arrays.asList(point1, point2);
    }

    public LocalDateTime getAchievedAt() {
        return achievedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Score score = (Score) o;
        return Objects.equals(id, score.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Score{game=" + game.getName() + ", result=" + point1 + "-" + point2 + "}";
    }
}