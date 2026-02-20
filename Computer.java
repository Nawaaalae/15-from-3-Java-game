package com.game.fifteenfromthree;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Computer extends Player {

    public Computer(String name) {
        super(name);
    }

    @Override
    public List<Card> swapCards(Scanner scanner, Deck deck) {
        List<Card> removedCards = new ArrayList<>();
        // Implement some logic for computer to decide which cards to swap
        // For example, the computer could randomly remove cards:
        int cardToRemove = (int) (Math.random() * getHand().size());
        removedCards.add(getHand().remove(cardToRemove));

        // Deal new cards to replace removed ones
        while (getHand().size() < 3) {
            getHand().add(deck.deal());
        }

        return removedCards;
    }
}
