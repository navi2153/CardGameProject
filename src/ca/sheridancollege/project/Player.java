package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private String name;
    private List<Card> hand = new ArrayList<>();
    private int roundsWon = 0;

    public Player(String name, List<Card> startingHand) {
        this.name = name;
        hand.addAll(startingHand);
    }

    public Card playCard() {
        if (!hand.isEmpty()) {
            return hand.remove(0);
        }
        return null;
    }

    public void collectCards(List<Card> cards) {
        hand.addAll(cards);
    }

    public int getCardCount() {
        return hand.size();
    }

    public void incrementRoundsWon() {
        roundsWon++;
    }

    public String getName() {
        return name;
    }

    public int getRoundsWon() {
        return roundsWon;
    }
}
