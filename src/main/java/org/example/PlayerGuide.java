package org.example;

import java.util.List;

public interface PlayerGuide {
    public enum Action {
        HIT,
        STAY,
        DOUBLE,
        SPLIT;
    }

    public Action getAction(Deck.Card dealerCard, List<Deck.Card> playerHand);
}
