package com.esieeit.projetsi;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Set;
import org.junit.jupiter.api.Test;
import com.esieeit.projetsi.domain.model.*;
import com.esieeit.projetsi.domain.enums.MatchStatus;
import com.esieeit.projetsi.domain.enums.Role;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GameWorkflowTest {
    @Test
    public void testGameWorkflow() {
        // Create a player
        Player player = new Player("John_Doe", "john.doe@se7en.com", Set.of(Role.PLAYER));
        assertNotNull(player);
        // Create a game
        Game game = new Game("Pong", "A classic arcade game", player);
        assertNotNull(game);
        // Start a game session
        GameSessions session = new GameSessions(game, player);
        assertNotNull(session);
        assertEquals(MatchStatus.STARTED, session.getStatus());
        // Simulate playing the game and achieving a score
        Score score = new Score(game, player, 1, 0);
        assertNotNull(score);
        assertEquals(game, score.getGame());
        assertEquals(player, score.getPlayers(1).get(0));
        assertEquals(1, score.getPoints().get(0));
        assertEquals(0, score.getPoints().get(1));
        // End the game session
        session.setStatus(MatchStatus.FINISHED);
        session.setEndedAt(LocalDateTime.now());
        assertEquals(MatchStatus.FINISHED, session.getStatus());
        assertNotNull(session.getEndedAt());
    }

}
