package com.game.fifteenfromthree;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Player {
    private String name;
    private List<Card> hand;
    private int totalScore;

    public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
        this.totalScore = 0;
    }

    // Add a card to the player's hand
    public void addCard(Card card) {
        hand.add(card);
    }

    // Get the player's hand (List of Cards)
    public List<Card> getHand() {
        return hand;
    }

    // Calculate the score for this hand
    public int calculateScore() {
        int score = 0;
        int aceCount = 0;

        // Calculate the score based on card values
        for (Card card : hand) {
            int cardValue = card.getValue();
            if (cardValue == 1) {  // Ace handling
                aceCount++;
            }
            score += cardValue;
        }

        // Adjust score for Aces (if necessary)
        for (int i = 0; i < aceCount; i++) {
            if (score <= 11) {
                score += 10;  // Convert Ace from 1 to 11 if it helps
            }
        }

        // Handle bonuses based on color and suit
        if (hand.size() == 3) {
            if (hand.get(0).getColor().equals(hand.get(1).getColor()) && hand.get(1).getColor().equals(hand.get(2).getColor())) {
                score -= 1;  // Same color penalty
            }
            if (hand.get(0).getSuit() == hand.get(1).getSuit() && hand.get(1).getSuit() == hand.get(2).getSuit()) {
                score -= 2;  // Same suit penalty
            }
        }

        return score;
    }

    // Swap (remove) cards from the player's hand
    public List<Card> swapCards(Scanner scanner, Deck deck) {
        List<Card> removedCards = new ArrayList<>();
        boolean validInput = false;

        while (!validInput) {
            System.out.print("\nEnter the numbers of the cards you want to remove (e.g., 1 3 5): ");
            String input = scanner.nextLine().trim();

            // Parse the input to extract the card numbers
            String[] inputs = input.split(" ");
            List<Integer> cardIndexes = new ArrayList<>();

            // Validate the user input for card removal
            for (String s : inputs) {
                try {
                    int index = Integer.parseInt(s) - 1; // Convert to 0-based index
                    if (index >= 0 && index < hand.size()) {
                        cardIndexes.add(index);  // Valid index, add to list
                    } else {
                        System.out.println("Invalid card index: " + (index + 1));  // Invalid index case
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter numbers.");  // Invalid input case (non-integer)
                }
            }

            // Ensure at least 2 cards are selected for removal
            if (cardIndexes.size() >= 2) {
                Collections.sort(cardIndexes, Collections.reverseOrder()); // Sort indices in reverse order to avoid out-of-bounds errors during removal
                for (int index : cardIndexes) {
                    Card removedCard = hand.get(index);  // Get the card to be removed
                    hand.remove(index);  // Remove the card from the hand
                    removedCards.add(removedCard);  // Add to the list of removed cards
                }
                validInput = true;  // Input is valid, exit loop
            } else {
                System.out.println("Please select at least 2 cards to remove.");  // Handle case where less than 2 cards are selected
            }
        }

        return removedCards;
    }

    // Add score to the player's total score
    public void addToTotalScore(int score) {
        this.totalScore += score;
    }

    // Get the player's total score
    public int getTotalScore() {
        return totalScore;
    }

    // Clear the player's hand
    public void clearHand() {
        hand.clear();
    }

    // Display the player's hand
    public void displayHand() {
        for (int i = 0; i < hand.size(); i++) {
            System.out.println((i + 1) + ". " + hand.get(i));
        }
    }

    // Get the player's name
    public String getName() {
        return name;
    }
}
