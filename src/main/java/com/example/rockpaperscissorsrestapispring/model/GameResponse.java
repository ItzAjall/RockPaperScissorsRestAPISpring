package com.example.rockpaperscissorsrestapispring.model;

import com.example.rockpaperscissorsrestapispring.enums.Choice;
import com.example.rockpaperscissorsrestapispring.enums.Winner;

import java.time.LocalDateTime;

public class GameResponse {
    private Choice userChoice;
    private Choice cpuChoice;
    private LocalDateTime time;
    private Winner winner;

    public GameResponse(Choice userChoice, Choice cpuChoice, Winner winner) {
        this.userChoice = userChoice;
        this.cpuChoice = cpuChoice;
        this.time = LocalDateTime.now();
        this.winner = winner;
    }

    public Choice getUserChoice() {
        return userChoice;
    }

    public void setUserChoice(Choice userChoice) {
        this.userChoice = userChoice;
    }

    public Choice getCpuChoice() {
        return cpuChoice;
    }

    public void setCpuChoice(Choice cpuChoice) {
        this.cpuChoice = cpuChoice;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public Winner getWinner() {
        return winner;
    }

    public void setWinner(Winner winner) {
        this.winner = winner;
    }
}