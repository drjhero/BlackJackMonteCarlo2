package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private double playerBank;
    private final Deck deck;
    private final CardCounter counter;
    private final PlayerGuide playerGuide;
    private final PlayerGuide dealerGuide;
    private final HandTotalCalculator handTotalCalculator;

    public Main(
            double playerStartingBank,
            Deck deck,
            CardCounter counter,
            PlayerGuide playerGuide,
            PlayerGuide dealerGuide,
            HandTotalCalculator handTotalCalculator) {
        this.playerBank = playerStartingBank;
        this.deck = deck;
        this.counter = counter;
        this.playerGuide = playerGuide;
        this.dealerGuide = dealerGuide;
        this.handTotalCalculator = handTotalCalculator;
    }

    private void oneGameLoop() {
        // Place bets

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
                PlayerGuide.Action action = playerGuide.getAction(dealerSecondCard, currentHand.getCards());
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
                    currentHand.doubleDown();
                }
                if (action == PlayerGuide.Action.SPLIT) {
                    Hand splitHand = currentHand.split();
                    playerHands.add(splitHand);
                }
                if (handTotalCalculator.calculateHandTotal(currentHand.getCards()) > 21) {
                    currentHand.finish();
                }
            }
        }

        // Dealer actions
        Hand dealerHand = new Hand();
        dealerHand.addCard(dealerFirstCard);
        dealerHand.addCard(dealerSecondCard);
        while (!dealerHand.isFinished()) {
            PlayerGuide.Action action = dealerGuide.getAction(dealerSecondCard, dealerHand.getCards());
            if (action == PlayerGuide.Action.STAY) {
                dealerHand.finish();
            }
            if (action == PlayerGuide.Action.HIT) {
                Deck.Card card = deck.dealCard();
                dealerHand.addCard(card);
                counter.countCard(card);
            }
            if (handTotalCalculator.calculateHandTotal(dealerHand.getCards()) > 21) {
                dealerHand.finish();
            }
        }

        // Determine winner
        // Payouts
        int dealerTotal = handTotalCalculator.calculateHandTotal(dealerHand.getCards());
        for (Hand hand : playerHands) {
            int playerTotal = handTotalCalculator.calculateHandTotal(hand.getCards());
            if (playerTotal > 21) {
                playerBank -= hand.getBet();
            }
            else if (dealerTotal > 21) {
                playerBank += hand.getBet();
            }
            else if (playerTotal > dealerTotal) {
                playerBank += hand.getBet();
            }
            else if (playerTotal < dealerTotal) {
                playerBank -= hand.getBet();
            }
            else {
                // Log a push
            }
        }

        // Check for shuffle
    }

    static void main() {
        int copies = 5;
        Deck deck = new Deck(copies);
        double startingPlayerBank = 5000;
        CardCounter counter;
        Main main = new Main(startingPlayerBank, deck, null, null, null, null);
        main.oneGameLoop();
    }
}
