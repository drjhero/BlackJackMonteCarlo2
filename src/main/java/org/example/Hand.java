package org.example;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Deck.Card> cards;
    private int bet;
    private boolean finished; // Hand cannot be played anymore, e.g., it doubled already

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
        return isFinished();
    }

    public void finish() {
        finished = true;
    }

    public Hand split() {
        Deck.Card card = cards.removeLast();
        Hand newHand = new Hand();
        newHand.addCard(card);
        newHand.placeBet(this.bet); // NOt sure I like accounting this here
        return newHand;
    }
}
