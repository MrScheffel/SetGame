/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The Board class represents the array of cards that are active in the game.
 * The board is always initialized as a 3 by 4 array of cards.
 * The user can claim that no sets are present.  If they are correct, the cards on the board will be returned to the deck and a new board will be drawn.
 */

// TODO: Catch if the draw method is called on a deck with 0 cards.
// TODO: Learn how to build frames or tables in java.

package set;

import cardProperties.CardProperty;
import cardProperties.Color;
import cardProperties.Number;
import cardProperties.Shading;
import cardProperties.Symbol;

public class Board {
	private Card[][] activeCardArray;
	
	/**
	 * The default constructor will create a full deck and draw the active cards into the array.
	 */
	public Board() {
		Deck gameDeck = new Deck();
		activeCardArray = new Card[3][4];
		
		for(int i = 0; i < activeCardArray.length; i++) {
			for(int j = 0; j < activeCardArray[i].length; j++) {
//				System.out.println(activeCardArray.length);
//				System.out.println(activeCardArray[i].length);
//				System.out.println("i = " + String.valueOf(i) + "\nj = " + String.valueOf(j));
//				System.out.println(activeCardArray[i][j]);
				activeCardArray[i][j] = gameDeck.draw();
			}
		}
	}
	
	/**
	 * A board can also be created using a specific deck.
	 * @param deck is the set of cards that will be used to create the board.
	 */
	public Board(Deck gameDeck) {
		activeCardArray = new Card[3][4];
		
		for(int i = 0; i < activeCardArray.length; i++) {
			for(int j = 0; i < activeCardArray[i].length; j++) {
				activeCardArray[i][j] = gameDeck.draw();
			}
		}
	}
	
	/*
	 * The toString method will create a full gameboard to be printed to the console.
	 * TODO: formatting!
	 */
	public String toString() {
		String returnString = "";
		
		returnString += "|_____________________________________________________________________________________________________________________________________________|\n";
		for(int i = 0; i < activeCardArray.length; i++) {
			returnString += "| ";
			for(int j = 0; j < activeCardArray[i].length; j++) {
				returnString += activeCardArray[i][j].toString() + "			";
			}
			returnString += "\n";
		}
		
		returnString += "|_____________________________________________________________________________________________________________________________________________|\n";
		
		return returnString;
	}
	
	
	/**
	 * A set is a group of three cards that, for each property, all share the same value or all have different values.
	 * Ex. One Red Full Squiggle, Two Red Blank Squiggle, Three Red Striped Squiggle.
	 * In the example, number is all different, color is the same, shading is all different, and symbol is all the same. 
	 * TODO: Remove hardcoding!!
	 * @param pos1 position of the first card.
	 * @param pos2 position of the second card.
	 * @param pos3 position of the third card.
	 * @return true if the group of cards in those positions is a set, else: false.
	 */
	public boolean isSet(Position pos1, Position pos2, Position pos3) {
		Card card1 = this.getCard(pos1);
		Card card2 = this.getCard(pos2);
		Card card3 = this.getCard(pos3);
		
		Card[] cards = new Card[] {card1, card2, card3};
		
		boolean colorSet = false;
		boolean numberSet = false;
		boolean shadingSet = false;
		boolean symbolSet = false;
		
		Color[] colors = new Color[3];
		Number[] numbers = new Number[3];
		Shading[] shadings = new Shading[3];
		Symbol[] symbols = new Symbol[3];
		
		for(int i = 0; i < 3; i++) {
			colors[i] = cards[i].getColor();
			numbers[i] = cards[i].getNumber();
			shadings[i] = cards[i].getShading();
			symbols[i] = cards[i].getSymbol();
		}
		
		if(checkPropertiesForSet(colors)) {
			colorSet = true;
		}
		
		if(checkPropertiesForSet(numbers)) {
			numberSet = true;
		}
		
		if(checkPropertiesForSet(shadings)) {
			shadingSet = true;
		}
		
		if(checkPropertiesForSet(symbols)) {
			symbolSet = true;
		}
		
		
		if(	colorSet &&
			numberSet &&
			shadingSet &&
			symbolSet) {
			return true;
		} else {
			return false;
		}
	}
	
	public Card getCard(Position pos) {
		return activeCardArray[pos.getRow()][pos.getCol()];
	}
	
	public static boolean checkPropertiesForSet(CardProperty[] list) {
		if(	list[0].getValue() == list[1].getValue() && 
			list[0].getValue() == list[2].getValue()) {
			// All same (transitive)
			return true;
		} else if(	list[0] != list[1] &&
					list[0] != list[2] &&
					list[1] != list[2]){
			return true;
		} else {
			return false;
		}
	}
}
