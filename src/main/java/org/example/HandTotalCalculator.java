package org.example;

import java.util.List;
import java.util.stream.Collectors;

public class HandTotalCalculator {
    public int calculateHandTotal(List<Deck.Card> cards) {
        // Sum all the cards
        // if no bust return
        // if bust and no aces return
        // turn one ace into a 1 and repeat

        List<Integer> cardValues = cards.stream().map(card -> card.value).collect(Collectors.toList());
        int handTotal = cardValues.stream().reduce(0, Integer::sum);
        if (handTotal <= 21) return handTotal;
        if (!cardValues.contains(11)) return handTotal;
        while(cardValues.contains(11)) {
            int index = cardValues.indexOf(11);
            cardValues.set(index, 1);
            handTotal = cardValues.stream().reduce(0, Integer::sum);
            if (handTotal <= 21) return handTotal;
        }
        return handTotal;
    }
}
