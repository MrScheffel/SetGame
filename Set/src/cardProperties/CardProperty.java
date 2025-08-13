/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The Card Property class is the parent class for all card properties.
 * Default sets value to -1 and property to "Undefined"
 */

package cardProperties;

public class CardProperty {
	public String property;
	public int value;
	
	/**
	 * Creates a card property object for a card.
	 */
	public CardProperty() {
		this.property = "Undefined";
		this.value = -1;
	}
	
	/**
	 * CardProperty.toString() returns String property;
	 */
	public String toString() {
		return this.property;
	}
	
	/**
	 * CardProperty.toString() returns int Value;
	 */
	public int getValue() {
		return this.value;
	}
}
