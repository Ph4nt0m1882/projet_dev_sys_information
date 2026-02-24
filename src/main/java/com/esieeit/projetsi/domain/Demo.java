package com.esieeit.projetsi.domain;

import com.esieeit.projetsi.domain.enums.SessionStatus;
import com.esieeit.projetsi.domain.model.Game;
import com.esieeit.projetsi.domain.model.GameSession;
import com.esieeit.projetsi.domain.model.User;

public class Demo {

    public static void main(String[] args) {
        User player1 = new User("player1@example.com", "player1", "hash123");
        Game game = new Game("Pong", "Classic Pong Game");

        GameSession session = new GameSession(1L);
        session.setStatus(SessionStatus.ACTIVE);

        System.out.println("Started game " + game.getName() + " for " + player1.getPseudo());
    }
}