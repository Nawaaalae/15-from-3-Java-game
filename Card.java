package com.game.fifteenfromthree;

public class Card {
    public enum Suit {
        HEARTS, DIAMONDS, CLUBS, SPADES
    }

    public enum Rank {
        ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING
    }

    private final Rank rank;
    private final Suit suit;

    public Card(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getValue() {
        switch (rank) {
            case ACE:
                return 11;
            case JACK:
            case QUEEN:
            case KING:
                return 10;
            default:
                return rank.ordinal() + 1;
        }
    }

    public String getColor() {
        if (suit == Suit.HEARTS || suit == Suit.DIAMONDS) {
            return "RED";
        } else {
            return "BLACK";
        }
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return rank.name() + " of " + suit.name();
    }
}
