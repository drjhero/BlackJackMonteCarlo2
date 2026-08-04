package org.example;

import java.util.List;

public interface PlayerGuide {
    public Action getAction(Deck.Card dealerCard, List<Deck.Card> playerHand);

    public enum Action {
        HIT,
        STAY,
        DOUBLE,
        SPLIT;
    }
}
