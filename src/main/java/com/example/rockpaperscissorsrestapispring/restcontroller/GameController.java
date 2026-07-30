package com.example.rockpaperscissorsrestapispring.restcontroller;


import com.example.rockpaperscissorsrestapispring.enums.Choice;
import com.example.rockpaperscissorsrestapispring.model.GameResponse;
import com.example.rockpaperscissorsrestapispring.model.UserChoice;
import com.example.rockpaperscissorsrestapispring.service.GameService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/play")
    public GameResponse play(@RequestBody UserChoice userChoice){
        return gameService.play(userChoice.getUserChoice());
    }
}
