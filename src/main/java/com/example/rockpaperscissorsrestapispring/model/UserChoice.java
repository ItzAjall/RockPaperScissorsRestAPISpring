package com.example.rockpaperscissorsrestapispring.model;

import com.example.rockpaperscissorsrestapispring.enums.Choice;

public class UserChoice {
    private Choice userChoice;

    public Choice getUserChoice() {
        return userChoice;
    }

    public void setUserChoice(Choice userChoice) {
        this.userChoice = userChoice;
    }
}
