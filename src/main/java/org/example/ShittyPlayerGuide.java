package org.example;

import java.util.List;

public class ShittyPlayerGuide implements PlayerGuide {
    @Override
    public Action getAction(Deck.Card dealerCard, List<Deck.Card> playerHand) {
        return Action.HIT;
    }
}
