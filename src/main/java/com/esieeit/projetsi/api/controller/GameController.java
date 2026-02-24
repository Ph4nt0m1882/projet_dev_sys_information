package com.esieeit.projetsi.api.controller;

import com.esieeit.projetsi.application.service.GameService;
import com.esieeit.projetsi.domain.model.Game;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public ResponseEntity<List<Game>> getActiveGames() {
        return ResponseEntity.ok(gameService.getActiveGames());
    }
}
