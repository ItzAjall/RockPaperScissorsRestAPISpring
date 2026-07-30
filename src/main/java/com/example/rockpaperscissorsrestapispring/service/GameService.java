package com.example.rockpaperscissorsrestapispring.service;

import com.example.rockpaperscissorsrestapispring.enums.Choice;
import com.example.rockpaperscissorsrestapispring.enums.Winner;
import com.example.rockpaperscissorsrestapispring.model.GameResponse;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GameService {
    private final Random rng;

    public GameService(Random rng) {
        this.rng = rng;
    }

    private Choice getCpuChoice(){
        return Choice.values()[rng.nextInt(Choice.values().length)];
    }

    private Winner calculateWinner(Choice user, Choice cpu) {

        if (user == cpu)
            return Winner.DRAW;

        if (
                (user == Choice.ROCK && cpu == Choice.SCISSORS) ||
                        (user == Choice.PAPER && cpu == Choice.ROCK) ||
                        (user == Choice.SCISSORS && cpu == Choice.PAPER)
        )
            return Winner.USER;

        return Winner.CPU;
    }

    public GameResponse play(Choice userChoice){
        Choice cpuChoice = getCpuChoice();
        Winner winner = calculateWinner(userChoice, cpuChoice);

        return new GameResponse(
                userChoice,
                cpuChoice,
                winner
        );
    }

}
