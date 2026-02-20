package com.game.fifteenfromthree;

import java.io.*;
import java.util.*;

public class HighScoreTable {
    private List<PlayerWithScore> highScores;

    public HighScoreTable() {
        highScores = new ArrayList<>();
        loadHighScores();
    }

    public void addHighScore(PlayerWithScore player) {
        highScores.add(player);
        Collections.sort(highScores, Comparator.comparingDouble(PlayerWithScore::getAvgScore).reversed());
        if (highScores.size() > 5) {
            highScores.remove(highScores.size() - 1);
        }
        saveHighScores();
    }

    public void displayHighScores() {
        System.out.println("\n===== High Scores =====");
        for (int i = 0; i < highScores.size(); i++) {
            PlayerWithScore player = highScores.get(i);
            System.out.println((i + 1) + ". " + player.getPlayerName() + " - " + player.getAvgScore());
        }
    }

    private void saveHighScores() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("highscores.txt"))) {
            for (PlayerWithScore player : highScores) {
                writer.write(player.getAvgScore() + " " + player.getPlayerName() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving high scores: " + e.getMessage());
        }
    }

    private void loadHighScores() {
        try (Buffered
