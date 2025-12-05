package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private Player player1;
    private Player player2;
    private int maxRounds = 20;
    private int currentRound = 0;

    public void start() {
        Deck deck = new Deck();
        deck.shuffle();

        List<Card> hand1 = deck.dealHalfDeck();
        List<Card> hand2 = deck.dealHalfDeck();

        player1 = new Player("Player 1", hand1);
        player2 = new Player("Player 2", hand2);

        playGame();
    }

    private void playGame() {
        while (currentRound < maxRounds && player1.getCardCount() > 0 && player2.getCardCount() > 0) {
            playRound();
            currentRound++;
        }

        displayFinalResults();
    }

    public void playRound() {
        List<Card> warPile = new ArrayList<>();

        Card card1 = player1.playCard();
        Card card2 = player2.playCard();

        if (card1 == null || card2 == null) {
            return;
        }

        warPile.add(card1);
        warPile.add(card2);

        System.out.println("\nROUND " + (currentRound + 1));
        System.out.println(player1.getName() + " plays: " + card1);
        System.out.println(player2.getName() + " plays: " + card2);

        if (card1.getValue() > card2.getValue()) {
            player1.collectCards(warPile);
            player1.incrementRoundsWon();
            displayRoundWinner(player1);
        } 
        else if (card2.getValue() > card1.getValue()) {
            player2.collectCards(warPile);
            player2.incrementRoundsWon();
            displayRoundWinner(player2);
        } 
        else {
            System.out.println("WAR!");
            handleWar(warPile);
        }
    }

    public void handleWar(List<Card> warPile) {
        if (player1.getCardCount() < 2 || player2.getCardCount() < 2) {
            return;
        }

        Card faceDown1 = player1.playCard();
        Card faceDown2 = player2.playCard();
        Card faceUp1 = player1.playCard();
        Card faceUp2 = player2.playCard();

        warPile.add(faceDown1);
        warPile.add(faceDown2);
        warPile.add(faceUp1);
        warPile.add(faceUp2);

        System.out.println(player1.getName() + " WAR card: " + faceUp1);
        System.out.println(player2.getName() + " WAR card: " + faceUp2);

        if (faceUp1.getValue() > faceUp2.getValue()) {
            player1.collectCards(warPile);
            player1.incrementRoundsWon();
            displayRoundWinner(player1);
        }
        else if (faceUp2.getValue() > faceUp1.getValue()) {
            player2.collectCards(warPile);
            player2.incrementRoundsWon();
            displayRoundWinner(player2);
        }
        else {
            System.out.println("ANOTHER WAR!");
            handleWar(warPile);
        }
    }

    public void displayRoundWinner(Player p) {
        System.out.println("Winner: " + p.getName());
    }

    private void displayFinalResults() {
        System.out.println("\n=== FINAL RESULTS ===");
        System.out.println(player1.getName() + " rounds won: " + player1.getRoundsWon());
        System.out.println(player2.getName() + " rounds won: " + player2.getRoundsWon());

        if (player1.getRoundsWon() > player2.getRoundsWon()) {
            System.out.println("PLAYER 1 WINS THE GAME!");
        } 
        else if (player2.getRoundsWon() > player1.getRoundsWon()) {
            System.out.println("PLAYER 2 WINS THE GAME!");
        } 
        else {
            System.out.println("THE GAME IS A DRAW!");
        }
    }
}
