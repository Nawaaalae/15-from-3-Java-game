package com.game.fifteenfromthree;

import java.util.List;

public class ReplayEntry {
    private int round;
    private String playerName;
    private List<Card> initialHand;
    private List<Card> removedCards;
    private List<Card> finalHand;
    private int score;
    private double avgScore;

    public ReplayEntry(int round, String playerName, List<Card> initialHand, List<Card> removedCards, List<Card> finalHand, int score, double avgScore) {
        this.round = round;
        this.playerName = playerName;
        this.initialHand = initialHand;
        this.removedCards = removedCards;
        this.finalHand = finalHand;
        this.score = score;
        this.avgScore = avgScore;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    public double getAvgScore() {
        return avgScore;
    }

    public void displayEntry() {
        System.out.println("Round " + round + " - " + playerName + "'s Turn:");
        System.out.println("Initial Hand: " + initialHand);
        System.out.println("Cards Removed: " + removedCards);
        System.out.println("Final Hand: " + finalHand);
        System.out.println("Score: " + score);
        System.out.println("Average Score: " + avgScore);
    }
}
