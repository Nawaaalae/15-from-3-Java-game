package com.game.fifteenfromthree;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🃏 Welcome to 15from3!");
        System.out.println("===================================");
        System.out.println("Your goal: finish each round with 3 cards totaling 15.");
        System.out.println("- J, Q, K = 10");
        System.out.println("- Ace = 1 or 11 (whichever helps)");
        System.out.println("- Bonuses: -1 for same color, -2 for same suit");
        System.out.println();

        System.out.println("Game Instructions:");
        System.out.println("1. You and others (or computer) get 5 cards.");
        System.out.println("2. Remove at least 2 to keep up to 3 cards.");
        System.out.println("3. Final hand value should aim for 15.");
        System.out.println("4. Bonuses: -1 (same color), -2 (same suit).");
        System.out.println("5. Results and replays follow after rounds.");
        System.out.println();

        System.out.println("Choose game mode:");
        System.out.println("1 - Multiplayer");
        System.out.println("2 - Play vs Computer");
        int mode = scanner.nextInt();
        scanner.nextLine();

        int numberOfPlayers;
        if (mode == 1) {
            System.out.print("Enter number of players (2-6): ");
            numberOfPlayers = getValidNumberOfPlayers(scanner);
        } else {
            numberOfPlayers = 2;
        }

        System.out.print("Enter number of rounds (1-5): ");
        int numberOfRounds = getValidNumberOfRounds(scanner);
        scanner.nextLine();

        List<Player> players = new ArrayList<>();
        HighScoreTable highScoreTable = new HighScoreTable();  // Initialize high score table

        if (mode == 2) {
            System.out.print("Enter name for Player 1: ");
            String name = scanner.nextLine();
            players.add(new Player(name));
            players.add(new Computer("Computer"));
        } else {
            for (int i = 0; i < numberOfPlayers; i++) {
                System.out.print("Enter name for Player " + (i + 1) + ": ");
                String name = scanner.nextLine();
                if (name.equalsIgnoreCase("computer")) {
                    players.add(new Computer("Computer"));
                } else {
                    players.add(new Player(name));
                }
            }
        }

        // Game loop
        for (int round = 1; round <= numberOfRounds; round++) {
            System.out.println("===== Round " + round + " =====");
            Game game = new Game(players, numberOfRounds);
            game.start();

            // Calculate and display each player's score
            for (Player player : players) {
                int score = player.calculateScore();
                System.out.println(player.getName() + " scored: " + score);
                
                // Add the player's score to the high score table
                PlayerWithScore playerWithScore = new PlayerWithScore(player.getName(), score);
                highScoreTable.addHighScore(playerWithScore);
            }

            // Display the high score table
            highScoreTable.displayHighScores();

            // Replay or end the game
            System.out.println("Would you like to view the replay? (yes/no): ");
            String replay = scanner.nextLine();
            if (replay.equalsIgnoreCase("yes")) {
                // Handle replay logic here
            }
        }

        scanner.close();
    }

    public static int getValidNumberOfPlayers(Scanner scanner) {
        int numPlayers;
        while (true) {
            try {
                numPlayers = Integer.parseInt(scanner.nextLine());
                if (numPlayers < 2 || numPlayers > 6) {
                    System.out.println("Invalid input. Number of players must be between 2 and 6.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return numPlayers;
    }

    public static int getValidNumberOfRounds(Scanner scanner) {
        int numRounds;
        while (true) {
            try {
                numRounds = Integer.parseInt(scanner.nextLine());
                if (numRounds < 1 || numRounds > 5) {
                    System.out.println("Invalid input. Number of rounds must be between 1 and 5.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return numRounds;
    }
}
