package org.example;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Deck.Card> cards;
    private int bet;
    private boolean finished;

    public Hand() {
        cards = new ArrayList<>();
        bet = 0;
        finished = false;
    }

    public void addCard(Deck.Card card) {
        cards.add(card);
    }

    public List<Deck.Card> getCards() {
        return cards;
    }

    public void placeBet(int bet) {
        this.bet = bet;
    }

    public void doubleDown() {
        bet *= 2;
        finished = true;
    }

    public boolean isFinished() {
        return finished;
    }

    public void finish() {
        finished = true;
    }

    public Hand split() {
        // Assert there are only 2 cards?
        Deck.Card card = cards.removeLast();
        Hand newHand = new Hand();
        newHand.addCard(card);
        newHand.placeBet(this.bet);
        return newHand;
    }

    public int getBet() {
        return bet;
    }

    public String toString() {
        String handString = "{";
        for (int i = 0; i < cards.size(); i++) {
            handString += cards.get(i);
            if (i < cards.size() - 1) {
                handString += ",";
            }
        }
        handString += "}";
        return handString;
    }
}
