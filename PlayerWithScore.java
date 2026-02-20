package com.game.fifteenfromthree;

public class PlayerWithScore {
    private String playerName;
    private double avgScore;

    public PlayerWithScore(String playerName, double avgScore) {
        this.playerName = playerName;
        this.avgScore = avgScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public double getAvgScore() {
        return avgScore;
    }
}
