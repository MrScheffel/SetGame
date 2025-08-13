/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The Number class assigns a number to property.
 * 0 = "One", 1 = "Two", 2 = "Three"
 * Default sets value to -1 and color to "Undefined"
 */

package cardProperties;

public class Number extends CardProperty {
	public Number() {
		super();
	}
	
	/**
	 * Creates a Number object for a card.
	 * @param value is an int value to specify the type of Symbol.
	 */
	public Number(int value) {
		this.value = value + 1;
		
		switch (value) {
		case 0:
			this.property = "One";
			break;
		case 1:
			this.property = "Two";
			break;
		case 2:
			this.property = "Three";
			break;
		default:
			this.property = "Undefined";
			this.value = -1;
			break;
		}
	}
}
