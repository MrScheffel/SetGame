/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The Deck class represents a deck of set cards.
 * It stores a list of cards in a stack structure, allowing for cards to be drawn in a random order.
 * When printed as a string it follows the form: number color shading symbol.
 * Ex. Three Green Full Squiggle
 */

package set;

import java.util.ArrayList;

public class Deck {
	ArrayList<Card> cards;
	
	
	/**
	 * The default constructor builds a new deck with every possible combination of card in a random order.
	 */
	public Deck() {
		cards = new ArrayList<Card>();
		
		// Each card will have 4 properties and 3 options for each property.
		// So, we will create a deck of size 3*3*3*3 = 81.
		for(int col = 0; col < 3; col++) {
			for(int num = 0; num < 3; num++) {
				for(int shade = 0; shade < 3; shade++) {
					for(int sym = 0; sym < 3; sym++) {
						cards.add(new Card(col, num, shade, sym));
					}
				}
			}
		}
	}
	
	public Card draw() {
		int size = cards.size();
		int randomNum = (int)(Math.random()*size);
		return cards.remove(randomNum);
	}
	
	public String toString() {
		String returnString = "";
		
		for(Card card : cards) {
			returnString += card.toString() + "\n";
		}
		
		return returnString;
	}
	
	public int getSize() {
		return cards.size();
	}
}
