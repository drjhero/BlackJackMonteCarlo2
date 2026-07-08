package org.example;

import junit.framework.TestCase;
import org.junit.jupiter.api.Assertions;

import java.util.List;

public class HandTotalCalculatorTest extends TestCase {

    public void testCalculateHandTotalUnder21() {
        HandTotalCalculator calculator = new HandTotalCalculator();
        List<Deck.Card> cards = List.of(Deck.Card.EIGHT_OF_CLUBS, Deck.Card.FIVE_OF_SPADES);
        int total = calculator.calculateHandTotal(cards);
        Assertions.assertEquals(13, total);
    }

    public void testCalculateHandTotalUnderOver21() {
        HandTotalCalculator calculator = new HandTotalCalculator();
        List<Deck.Card> cards = List.of(Deck.Card.EIGHT_OF_CLUBS, Deck.Card.FIVE_OF_SPADES, Deck.Card.JACK_OF_SPADES);
        int total = calculator.calculateHandTotal(cards);
        Assertions.assertEquals(23, total);
    }

    public void testCalculateHandTotalExactly21() {
        HandTotalCalculator calculator = new HandTotalCalculator();
        List<Deck.Card> cards = List.of(Deck.Card.ACE_OF_CLUBS, Deck.Card.JACK_OF_SPADES);
        int total = calculator.calculateHandTotal(cards);
        Assertions.assertEquals(21, total);
    }

    public void testCalculateHandTotalOver21OneAce() {
        HandTotalCalculator calculator = new HandTotalCalculator();
        List<Deck.Card> cards = List.of(Deck.Card.ACE_OF_CLUBS, Deck.Card.JACK_OF_SPADES, Deck.Card.FIVE_OF_CLUBS);
        int total = calculator.calculateHandTotal(cards);
        Assertions.assertEquals(16, total);
    }

    public void testCalculateHandTotalOver21TwoAce() {
        HandTotalCalculator calculator = new HandTotalCalculator();
        List<Deck.Card> cards = List.of(Deck.Card.ACE_OF_CLUBS, Deck.Card.ACE_OF_DIAMONDS, Deck.Card.EIGHT_OF_CLUBS);
        int total = calculator.calculateHandTotal(cards);
        Assertions.assertEquals(20, total);
    }
}