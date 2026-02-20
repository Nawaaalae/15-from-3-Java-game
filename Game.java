package com.game.fifteenfromthree;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class Game {
    private List<Player> players;
    private int rounds;
    private Deck deck;
    private List<ReplayEntry> replayEntries;
    private final String HIGH_SCORE_FILE = "highscores.txt";

    public Game(List<Player> players, int rounds) {
        this.players = players;
        this.rounds = rounds;
        this.replayEntries = new ArrayList<>();
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        for (int round = 1; round <= rounds; round++) {
            System.out.println("\n===== Round " + round + " =====");
            deck = new Deck(); // new shuffled deck per round
            deck.shuffle();

            for (Player player : players) {
                List<Card> initialHand = new ArrayList<>();
                for (int i = 0; i < 5; i++) {
                    Card card = deck.deal();
                    player.addCard(card);
                    initialHand.add(card);
                }

                System.out.println("\n" + player.getName() + "'s turn:");
                player.displayHand();

                List<Card> removedCards = player.swapCards(scanner, deck);
                player.displayHand();

                int score = player.calculateScore();
                player.addToTotalScore(score);
                double avgScore = (double) player.getTotalScore() / round;

                replayEntries.add(new ReplayEntry(round, player.getName(), initialHand, removedCards, new ArrayList<>(player.getHand()), score, avgScore));
                player.clearHand();

                displayCongratsMessage(player); // Display congratulatory message after each round
            }
        }

        displayFinalScores();
        saveHighScores();
        offerReplay(scanner);
        showHighScoreTable();

        scanner.close();
    }

    private void displayCongratsMessage(Player player) {
        System.out.println("\n===== Congratulations, " + player.getName() + " =====");
        System.out.println("You finished with a total score of: " + player.getTotalScore());
        if (player.getTotalScore() >= 50) {
            System.out.println("Amazing! You're a 15from3 master!");
        } else if (player.getTotalScore() >= 30) {
            System.out.println("Great job! You're getting better!");
        } else {
            System.out.println("Well played! Keep practicing!");
        }
        System.out.println("Thank you for playing 15from3!");
    }

    private void displayFinalScores() {
        System.out.println("\n===== Final Scores =====");
        for (Player player : players) {
            System.out.println(player.getName() + ": " + player.getTotalScore() + " points");
        }
    }

    private void saveHighScores() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(HIGH_SCORE_FILE, true))) {
            for (Player player : players) {
                double avgScore = Math.round((double) player.getTotalScore() / rounds * 100.0) / 100.0;
                writer.println(avgScore + " " + player.getName());
            }
        } catch (IOException e) {
            System.out.println("Error saving high scores: " + e.getMessage());
        }
    }

    private void offerReplay(Scanner scanner) {
        System.out.print("\nWould you like to view the replay? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        if (response.equals("yes") || response.equals("y")) {
            for (ReplayEntry entry : replayEntries) {
                System.out.println("\n----------------------------");
                entry.displayEntry();
            }
        }
    }

    private void showHighScoreTable() {
        System.out.println("\n===== High Score Table (Top 5) =====");
        try (Scanner fileScanner = new Scanner(new java.io.File(HIGH_SCORE_FILE))) {
            List<PlayerWithScore> highScores = new ArrayList<>();
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(" ");
                if (parts.length == 2) {
                    double score = Double.parseDouble(parts[0]);
                    String playerName = parts[1];
                    highScores.add(new PlayerWithScore(playerName, score));
                }
            }

            highScores.sort(Comparator.comparingDouble(PlayerWithScore::getAvgScore).reversed());
            for (int i = 0; i < Math.min(5, highScores.size()); i++) {
                PlayerWithScore player = highScores.get(i);
                System.out.println((i + 1) + ". " + player.getPlayerName() + " - " + player.getAvgScore());
            }
        } catch (IOException e) {
            System.out.println("No high scores found yet.");
        }
    }
}
