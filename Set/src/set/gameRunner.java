package set;

import java.util.Scanner;

public class gameRunner {
	public static void main(String[] args) {
		// Test: Build a board and print it to the console;
		Board gameBoard = new Board();
		System.out.println(gameBoard.toString());
		
		Scanner input = new Scanner(System.in);
		int row;
		int col;
		
		Position[] positions = new Position[3];
		
		for(int i = 0; i < 3; i++) {
			System.out.println("Row " + String.valueOf(i+1) + ": ");
			row = input.nextInt();
			System.out.println("Col " + String.valueOf(i+1) + ": ");
			col = input.nextInt();
			positions[i] = new Position(row, col);
		}
		
		System.out.println(String.valueOf(gameBoard.isSet(positions[0], positions[1], positions[2])));
		
		input.close();
		
		
//		// ___________________________________________________________________
//		// TEST: Create a deck, draw a card, and print the card to console.
//		Deck gameDeck = new Deck();
//		
//		System.out.println(gameDeck.toString());
//		System.out.println("Deck size: " + String.valueOf(gameDeck.getSize()));
//		
//		Card topCard = gameDeck.draw();
//		System.out.println(topCard.toString());
//		
//		System.out.println("Deck size: " + String.valueOf(gameDeck.getSize()));
		
		
		// ___________________________________________________________________
//		// TEST: Create and print Cards.
//		Card testCard1 = new Card();
//		Card testCard2 = new Card(0, 0, 0, 0);
//		
//		System.out.println(testCard1.toString());
//		System.out.println(testCard2.toString());
	}
}
