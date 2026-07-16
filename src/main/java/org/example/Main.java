package org.example;

import org.example.Deck.Card;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
    private final Logger logger;

    public Main(
            double playerStartingBank,
            Deck deck,
            CardCounter counter,
            PlayerGuide playerGuide,
            PlayerGuide dealerGuide,
            HandTotalCalculator handTotalCalculator,
            Logger logger) {
        this.playerBank = playerStartingBank;
        this.deck = deck;
        this.counter = counter;
        this.playerGuide = playerGuide;
        this.dealerGuide = dealerGuide;
        this.handTotalCalculator = handTotalCalculator;
        this.logger = logger;
    }

    private class DealtCards {
        Card playerFirstCard;
        Card playerSecondCard;
        Card dealerFirstCard;
        Card dealerSecondCard;

        DealtCards (Card playerFirstCard, Card playerSecondCard, Card dealerFirstCard, Card dealerSecondCard) {
            this.playerFirstCard = playerFirstCard;
            this.playerSecondCard = playerSecondCard;
            this.dealerFirstCard = dealerFirstCard;
            this.dealerSecondCard = dealerSecondCard;
        }
    }

    private DealtCards dealCards() {
        Card playerFirstCard = deck.dealCard();
        counter.countCard(playerFirstCard);
        logger.atInfo().log("Player dealt: " + playerFirstCard);

        Card dealerFirstCard = deck.dealCard();
        counter.countCard(dealerFirstCard);
        logger.atInfo().log("Dealer dealt: " + dealerFirstCard);

        Card playerSecondCard = deck.dealCard();
        counter.countCard(playerSecondCard);
        logger.atInfo().log("Player dealt: " + playerSecondCard);

        Card dealerSecondCard = deck.dealCard();
        counter.countCard(dealerSecondCard);
        logger.atInfo().log("Dealer dealt: " + dealerSecondCard);

        return new DealtCards(playerFirstCard, playerSecondCard, dealerFirstCard, dealerSecondCard);
    }

    private void oneGameLoop() {
        // Create an object to keep track of all game wins/losses

        // Place bets

        DealtCards dealtCards = dealCards();

        // Check for black jacks
        boolean dealerBlackjack = dealtCards.dealerFirstCard.value + dealtCards.dealerSecondCard.value == 21;
        logger.atInfo().log("Dealer black jack: " + dealerBlackjack);

        boolean playerBlackjack = dealtCards.playerFirstCard.value + dealtCards.playerSecondCard.value == 21;
        logger.atInfo().log("Player black jack: " + playerBlackjack);

        if (dealerBlackjack && playerBlackjack) {
            logger.atInfo().log("Game is a push; both players had a black jack.");
        } else if (dealerBlackjack) {
            // TODO: missing option to offer insurance
            logger.atInfo().log("Dealer wins by black jack.");
        } else if (playerBlackjack) {
            logger.atInfo().log("Player wins by black jack.");
        } // Missing logged game state

        Hand playerHand = new Hand();
        playerHand.addCard(dealtCards.playerFirstCard);
        playerHand.addCard(dealtCards.playerSecondCard);
        List<Hand> playerHands = new ArrayList<>();
        playerHands.add(playerHand);

        // We may need a split count. I think most casinos cap the max number of splits.
        boolean playerBust = false;

        for (int i = 0; i < playerHands.size(); i++) {
            Hand currentHand = playerHands.get(i);
            logger.atInfo().log("Playing hand: " + currentHand);
            while (!currentHand.isFinished()) {
                PlayerGuide.Action action = playerGuide.getAction(dealtCards.dealerSecondCard, currentHand.getCards());
                int handTotal = handTotalCalculator.calculateHandTotal(currentHand.getCards()); // Maybe move this inside Hand class?
                if (handTotal > 21) {
                    currentHand.finish();
                    logger.atInfo().log("Player busts. Total is: " + handTotal);
                    playerBust = true;
                }
                else if (action == PlayerGuide.Action.STAY) {
                    currentHand.finish();
                    logger.atInfo().log("Player stays.");
                }
                else if (action == PlayerGuide.Action.HIT) {
                    Card card = deck.dealCard();
                    currentHand.addCard(card);
                    counter.countCard(card);
                    logger.atInfo().log("Player hits. Hand is now: " + currentHand);
                }
                else if (action == PlayerGuide.Action.DOUBLE) {
                    Card card = deck.dealCard();
                    counter.countCard(card);
                    currentHand.addCard(card);
                    currentHand.doubleDown(); // Put this together with adding the card?
                    logger.atInfo().log("Player doubles down. Hand is now: " + currentHand);
                }
                else if (action == PlayerGuide.Action.SPLIT) {
                    Hand splitHand = currentHand.split();
                    playerHands.add(splitHand);
                    logger.atInfo().log(
                            "Player splits. Current hand is now: " + currentHand + " New hand is now: " + splitHand);
                }
            }
        }

        // Dealer actions
        Hand dealerHand = new Hand();
        dealerHand.addCard(dealtCards.dealerFirstCard);
        dealerHand.addCard(dealtCards.dealerSecondCard);
        if (!playerBust) {
            while (!dealerHand.isFinished()) {
                PlayerGuide.Action action = dealerGuide.getAction(dealtCards.dealerSecondCard, dealerHand.getCards());
                if (action == PlayerGuide.Action.STAY) {
                    logger.atInfo().log("Dealer stays. Hand is: " + dealerHand);
                    dealerHand.finish();
                }
                if (action == PlayerGuide.Action.HIT) {
                    Card card = deck.dealCard();
                    dealerHand.addCard(card);
                    counter.countCard(card);
                    logger.atInfo().log("Dealer hits. Hand is: " + dealerHand);
                }
                if (handTotalCalculator.calculateHandTotal(dealerHand.getCards()) > 21) {
                    dealerHand.finish();
                    logger.atInfo().log("Dealer busts. Hand is: " + dealerHand);
                }
            }
        }

        // Determine winner
        // Payouts
        int dealerTotal = handTotalCalculator.calculateHandTotal(dealerHand.getCards());
        logger.atInfo().log("Dealer hand is: " + dealerHand + " Dealer total is: " + dealerTotal);
        for (Hand hand : playerHands) {
            int playerTotal = handTotalCalculator.calculateHandTotal(hand.getCards());
            logger.atInfo().log("Player hand is: " + playerHand + " Player total is: " + playerTotal);
            if (playerTotal > 21) {
                logger.atInfo().log("Player busts. Player loses $" + hand.getBet());
                playerBank -= hand.getBet();
            }
            else if (dealerTotal > 21) {
                logger.atInfo().log("Dealer busts. Player wins $" + hand.getBet());
                playerBank += hand.getBet();
            }
            else if (playerTotal > dealerTotal) {
                logger.atInfo().log("Player total is greater. Player wins $" + hand.getBet());
                playerBank += hand.getBet();
            }
            else if (playerTotal == dealerTotal) {
                logger.atInfo().log("Push.");
            }
            else if (playerTotal < dealerTotal) {
                logger.atInfo().log("Dealer total is greater. Player loses $" + hand.getBet());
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
        CardCounter counter = new ShittyCardCounter();
        PlayerGuide playerGuide = new ShittyPlayerGuide();
        PlayerGuide dealerGuide = new ShittyPlayerGuide();
        HandTotalCalculator handTotalCalculator = new HandTotalCalculator();
        Logger logger = LoggerFactory.getLogger(Main.class);
        Main main =
                new Main(
                        startingPlayerBank,
                        deck,
                        counter,
                        playerGuide,
                        dealerGuide,
                        handTotalCalculator,
                        logger);
        main.oneGameLoop();
    }
}
