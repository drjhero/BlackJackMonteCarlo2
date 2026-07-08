package org.example;

import com.google.common.collect.ImmutableList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Deck {

    private List<Card> cards;

    public enum Suit {
        CLUBS,
        HEARTS,
        SPADES,
        DIAMONDS
    }

    public enum Card {
        TWO_OF_CLUBS(Suit.CLUBS, 2),
        THREE_OF_CLUBS(Suit.CLUBS, 3),
        FOUR_OF_CLUBS(Suit.CLUBS, 4),
        FIVE_OF_CLUBS(Suit.CLUBS, 5),
        SIX_OF_CLUBS(Suit.CLUBS, 6),
        SEVEN_OF_CLUBS(Suit.CLUBS, 7),
        EIGHT_OF_CLUBS(Suit.CLUBS, 8),
        NINE_OF_CLUBS(Suit.CLUBS, 9),
        TEN_OF_CLUBS(Suit.CLUBS, 10),
        JACK_OF_CLUBS(Suit.CLUBS, 10),
        QUEEN_OF_CLUBS(Suit.CLUBS, 10),
        KING_OF_CLUBS(Suit.CLUBS, 10),
        ACE_OF_CLUBS(Suit.CLUBS, 11),
        TWO_OF_HEARTS(Suit.HEARTS, 2),
        THREE_OF_HEARTS(Suit.HEARTS, 3),
        FOUR_OF_HEARTS(Suit.HEARTS, 4),
        FIVE_OF_HEARTS(Suit.HEARTS, 5),
        SIX_OF_HEARTS(Suit.HEARTS, 6),
        SEVEN_OF_HEARTS(Suit.HEARTS, 7),
        EIGHT_OF_HEARTS(Suit.HEARTS, 8),
        NINE_OF_HEARTS(Suit.HEARTS, 9),
        TEN_OF_HEARTS(Suit.HEARTS, 10),
        JACK_OF_HEARTS(Suit.HEARTS, 10),
        QUEEN_OF_HEARTS(Suit.HEARTS, 10),
        KING_OF_HEARTS(Suit.HEARTS, 10),
        ACE_OF_HEARTS(Suit.HEARTS, 11),
        TWO_OF_SPADES(Suit.SPADES, 2),
        THREE_OF_SPADES(Suit.SPADES, 3),
        FOUR_OF_SPADES(Suit.SPADES, 4),
        FIVE_OF_SPADES(Suit.SPADES, 5),
        SIX_OF_SPADES(Suit.SPADES, 6),
        SEVEN_OF_SPADES(Suit.SPADES, 7),
        EIGHT_OF_SPADES(Suit.SPADES, 8),
        NINE_OF_SPADES(Suit.SPADES, 9),
        TEN_OF_SPADES(Suit.SPADES, 10),
        JACK_OF_SPADES(Suit.SPADES, 10),
        QUEEN_OF_SPADES(Suit.SPADES, 10),
        KING_OF_SPADES(Suit.SPADES, 10),
        ACE_OF_SPADES(Suit.SPADES, 11),
        TWO_OF_DIAMONDS(Suit.SPADES, 2),
        THREE_OF_DIAMONDS(Suit.SPADES, 3),
        FOUR_OF_DIAMONDS(Suit.SPADES, 4),
        FIVE_OF_DIAMONDS(Suit.SPADES, 5),
        SIX_OF_DIAMONDS(Suit.SPADES, 6),
        SEVEN_OF_DIAMONDS(Suit.SPADES, 7),
        EIGHT_OF_DIAMONDS(Suit.SPADES, 8),
        NINE_OF_DIAMONDS(Suit.SPADES, 9),
        TEN_OF_DIAMONDS(Suit.SPADES, 10),
        JACK_OF_DIAMONDS(Suit.SPADES, 10),
        QUEEN_OF_DIAMONDS(Suit.SPADES, 10),
        KING_OF_DIAMONDS(Suit.SPADES, 10),
        ACE_OF_DIAMONDS(Suit.SPADES, 11);

        public final Suit suit;
        public final int value;

        Card(Suit suit, int value) {
            this.suit = suit;
            this.value = value;
        }
    }

    Deck(int copies) {
        shuffleDeck(copies);
    }

    public int remainingCards() {
        return cards.size();
    }

    public Card dealCard() {
        return cards.removeFirst();
    }

    public void shuffleDeck(int copies) {
        cards = new ArrayList<>();
        for (int i = 0; i < copies; i++) {
            List<Card> allCards = Arrays.stream(Card.values()).toList();
            cards.addAll(allCards);
        }
        Collections.shuffle(cards);
    }
}
