package org.example;

public interface CardCounter {
    public void countCard(Deck.Card card);
    public void resetCount();
    public int getCount();
}
