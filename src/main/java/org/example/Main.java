package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private final Deck deck;
    private final CardCounter counter;
    private final PlayerGuide guide;
    private final HandTotalCalculator handTotalCalculator;

    public Main(Deck deck, CardCounter counter, PlayerGuide guide, HandTotalCalculator handTotalCalculator) {
        this.deck = deck;
        this.counter = counter;
        this.guide = guide;
        this.handTotalCalculator = handTotalCalculator;
    }

    private void oneGameLoop() {
        // Bet
        int bet = 10; // update based on current count

        // Deal cards
        Deck.Card playerFirstCard = deck.dealCard();
        counter.countCard(playerFirstCard);
        Deck.Card dealerFirstCard = deck.dealCard();
        counter.countCard(dealerFirstCard);
        Deck.Card playerSecondCard = deck.dealCard();
        counter.countCard(playerSecondCard);
        Deck.Card dealerSecondCard = deck.dealCard();
        counter.countCard(dealerSecondCard);

        // Check for black jacks
        boolean dealerBlackjack = dealerFirstCard.value + dealerSecondCard.value == 21;
        boolean playerBlackjack = playerFirstCard.value + playerSecondCard.value == 21;
        if (dealerBlackjack && playerBlackjack) {
            // push
        } else if (dealerBlackjack) {
            // TODO: missing option to offer insurance
            // dealer wins
        } else if (playerBlackjack) {
            // player wins
        }

        // We need a hand abstraction and then a collection of hands to support splitting

        Hand playerHand = new Hand();
        playerHand.addCard(playerFirstCard);
        playerHand.addCard(playerSecondCard);
        // Set bet
        List<Hand> playerHands = new ArrayList<>();
        playerHands.add(playerHand);

        // We may need a split count. I think most casinos cap the max number of splits.

        for (int i = 0; i < playerHands.size(); i++) {
            Hand currentHand = playerHands.get(i);
            while (!currentHand.isFinished()) {
                PlayerGuide.Action action = guide.getAction(dealerSecondCard, currentHand.getCards());
                if (action == PlayerGuide.Action.STAY) {
                    currentHand.finish();
                }
                if (action == PlayerGuide.Action.HIT) {
                    Deck.Card card = deck.dealCard();
                    currentHand.addCard(card);
                    counter.countCard(card);
                }
                if (action == PlayerGuide.Action.DOUBLE) {
                    Deck.Card card = deck.dealCard();
                    counter.countCard(card);
                    currentHand.addCard(card);
                    currentHand.doubleDown(); // Sets state which I don't love. I need to track player spend here
                }
                if (action == PlayerGuide.Action.SPLIT) {
                    Hand splitHand = currentHand.split();
                    playerHands.add(splitHand); // This will cause a concurrent modification error
                    // I need to track player spend here
                }
                if (handTotalCalculator.calculateHandTotal(currentHand.getCards()) > 21) {
                    currentHand.finish();
                }
            }
        }

        // Dealer actions
        // Determine winner
        // Payouts
        // Check for shuffle
        // Place bet
    }

    static void main() {
        int copies = 5;
        Deck deck = new Deck(copies);
        CardCounter counter;
        Main main = new Main(deck, null, null, null);
        main.oneGameLoop();
    }
}
