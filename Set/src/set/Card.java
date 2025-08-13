/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The Card class represents a single set card.
 * It has a color, number, shading and symbol.
 * When printed as a string it follows the form: number color shading symbol.
 * Ex. Three Green Full Squiggle
 */

package set;

import cardProperties.Color;
import cardProperties.Number;
import cardProperties.Shading;
import cardProperties.Symbol;

public class Card {
	private Color color;
	private Number number;
	private Shading shading;
	private Symbol symbol;
	
	/**
	 * A card created without parameters will be "Undefined" with all values -1.
	 */
	public Card() {
		this.color = new Color();
		this.number = new Number();
		this.shading = new Shading();
		this.symbol = new Symbol();
	}
	
	/**
	 * A "Defined" card is created using an integer value for each property.
	 */
	public Card(int color, 
				int number, 
				int shading, 
				int symbol) {
		this.color = new Color(color);
		this.number = new Number(number);
		this.shading = new Shading(shading);
		this.symbol = new Symbol(symbol);
	}
	
	public String toString() {
		String returnString = 	this.number.toString() + " " +
								this.color.toString() + " " +
								this.shading.toString() + " " +
								this.symbol.toString();
		return returnString;
	}
	
	public Color getColor() {
		return color;
	}
	
	public Number getNumber() {
		return number;
	}
	
	public Shading getShading() {
		return shading;
	}
	
	public Symbol getSymbol() {
		return symbol;
	}
}
