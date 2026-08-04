package org.example;

import static org.example.PlayerGuide.Action.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Some random guide I found on Amazon. <a href="https://www.amazon.com/dp/0982119151">Link</a>
 * Pairs are not shared for free.
 */
public class KennethSmithPlayerGuide implements PlayerGuide {
  private final HandTotalCalculator handTotalCalculator;

  public KennethSmithPlayerGuide(HandTotalCalculator handTotalCalculator) {
    this.handTotalCalculator = handTotalCalculator;
  }

  @Override
  public Action getAction(Deck.Card dealerCard, List<Deck.Card> playerHand) {
    int handTotal = handTotalCalculator.calculateHandTotal(playerHand);

    if (isAPairOfAces(playerHand)) {
      return SPLIT; // Always split a pair of ACES
    }
    if (handTotal == 3) {
      return HIT;
    }
    if (handTotal == 4) {
      if (isAPair(playerHand)) {
        if (dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return SPLIT;
      }
      return HIT;
    }
    if (handTotal == 5) {
      return HIT;
    }
    if (handTotal == 6) {
      if (isAPair(playerHand)) {
        if (dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return SPLIT;
      }
      return HIT;
    }
    if (handTotal == 7) {
      return HIT;
    }
    if (handTotal == 8) {
      if (isAPair(playerHand)) {
        if (dealerCard.value == 5 || dealerCard.value == 6) {
          return SPLIT;
        }
        return HIT;
      }
      return HIT;
    }
    if (handTotal == 9) {
      if (dealerCard.value == 2
          || dealerCard.value == 7
          || dealerCard.value == 8
          || dealerCard.value == 9
          || dealerCard.value == 10
          || dealerCard.value == 1) {
        return HIT;
      } else {
        return DOUBLE;
      }
    }
    if (handTotal == 10) {
      if (isAPair(playerHand)) {
        if (dealerCard.value == 10 || dealerCard.value == 1) {
          return HIT;
        }
        return DOUBLE;
      } // Card has same values for Pair and other 10s
      if (dealerCard.value == 10 || dealerCard.value == 1) {
        return HIT;
      } else {
        return DOUBLE;
      }
    }
    if (handTotal == 11) {
      return DOUBLE;
    }
    if (handTotal == 12) {
      if (isAPair(playerHand)) {
        if (dealerCard.value == 7
            || dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return SPLIT;
      }
      if (dealerCard.value == 2
          || dealerCard.value == 3
          || dealerCard.value == 7
          || dealerCard.value == 8
          || dealerCard.value == 9
          || dealerCard.value == 10
          || dealerCard.value == 1) {
        return STAY;
      }
    }
    if (handTotal == 13) {
      if (softThirteen(playerHand)) {
        if (dealerCard.value == 2
            || dealerCard.value == 3
            || dealerCard.value == 4
            || dealerCard.value == 7
            || dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return DOUBLE;
      }
      if (dealerCard.value == 7
          || dealerCard.value == 8
          || dealerCard.value == 9
          || dealerCard.value == 10
          || dealerCard.value == 1) {
        return HIT;
      }
      return STAY;
    }
    if (handTotal == 14) {
      if (isAPair(playerHand)) {
        if (dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return DOUBLE;
      }
      if (softFourteen(playerHand)) {
        if (dealerCard.value == 2
            || dealerCard.value == 3
            || dealerCard.value == 4
            || dealerCard.value == 7
            || dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return DOUBLE;
      }
      if (dealerCard.value == 7
          || dealerCard.value == 8
          || dealerCard.value == 9
          || dealerCard.value == 10
          || dealerCard.value == 1) {
        return HIT;
      }
      return STAY;
    }
    if (handTotal == 15) {
      if (softFifteen(playerHand)) {
        if (dealerCard.value == 2
            || dealerCard.value == 3
            || dealerCard.value == 7
            || dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return DOUBLE;
      }
      if (dealerCard.value == 7 || dealerCard.value == 8 || dealerCard.value == 9) {
        return HIT;
      }
      if (dealerCard.value == 10 || dealerCard.value == 1) {
        return HIT; // TODO implement surrendering
      }
      return STAY;
    }
    if (handTotal == 16) {
      if (isAPair(playerHand)) {
        return SPLIT; // Always split 8s
      }
      if (softSixteen(playerHand)) {
        if (dealerCard.value == 2
            || dealerCard.value == 3
            || dealerCard.value == 7
            || dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return DOUBLE;
      }
      if (dealerCard.value == 7 || dealerCard.value == 8) {
        return HIT;
      }
      if (dealerCard.value == 9 || dealerCard.value == 10 || dealerCard.value == 1) {
        return HIT; // TODO implement surrendering
      }
      return STAY;
    }
    if (handTotal == 17) {
      if (softSeventeen(playerHand)) {
        if (dealerCard.value == 2
            || dealerCard.value == 7
            || dealerCard.value == 8
            || dealerCard.value == 9
            || dealerCard.value == 10
            || dealerCard.value == 1) {
          return HIT;
        }
        return DOUBLE;
      }
      if (dealerCard.value == 1) {
        return STAY; // TODO implement surrendering
      }
      return STAY;
    }
    if (handTotal == 18) {
      if (isAPair(playerHand)) {
        if (dealerCard.value == 7 || dealerCard.value == 10 || dealerCard.value == 1) {
          return STAY;
        }
        return SPLIT;
      }
      if (softEighteen(playerHand)) {
        if (dealerCard.value == 2
            || dealerCard.value == 3
            || dealerCard.value == 4
            || dealerCard.value == 5
            || dealerCard.value == 6) {
          return DOUBLE;
        }
        if (dealerCard.value == 7 || dealerCard.value == 8) {
          return STAY;
        }
        return HIT;
      }
      return STAY; // This is not specified on the card
    }
    if (handTotal == 19) {
      if (softNineteen(playerHand)) {
        if (dealerCard.value == 6) {
          return DOUBLE;
        }
        return STAY;
      }
      return STAY; // This is not specified on the card
    }
    if (handTotal == 20) {
      if (isAPair(playerHand)) {
        return STAY;
      }
      if (softTwenty(playerHand)) {
        return STAY;
      }
      return STAY; // This is not specified on the card
    }
    if (handTotal == 21) {
      return STAY;
    }

    return null;
  }

  private boolean softThirteen(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 2);
  }

  private boolean softFourteen(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 3);
  }

  private boolean softFifteen(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 4);
  }

  private boolean softSixteen(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 5);
  }

  private boolean softSeventeen(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 6);
  }

  private boolean softEighteen(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 7);
  }

  private boolean softNineteen(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 8);
  }

  private boolean softTwenty(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().anyMatch(x -> x.value == 1)
        && playerHand.stream().anyMatch(x -> x.value == 9);
  }

  private boolean isAPair(List<Deck.Card> playerHand) {
    return playerHand.size() == 2
        && playerHand.stream().map(x -> x.value).collect(Collectors.toSet()).size() == 1;
  }

  private boolean isAPairOfAces(List<Deck.Card> playerHand) {
    return playerHand.size() == 2 && playerHand.get(0).value == 1 && playerHand.get(1).value == 1;
  }
}
