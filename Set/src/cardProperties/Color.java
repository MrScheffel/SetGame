/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The color class assigns a color string to property.
 * 0 = Green, 1 = Blue, 2 = Red
 * Default sets value to -1 and color to "Undefined"
 */

package cardProperties;

public class Color extends CardProperty {
	public Color() {
		super();
	}
	
	/**
	 * Creates a color object for a card.
	 * @param value is an int value to create a card.
	 */
	public Color(int value) {
		this.value = value;
		
		switch (value) {
		case 0:
			this.property = "Green";
			break;
		case 1:
			this.property = "Blue";
			break;
		case 2:
			this.property = "Red";
			break;
		default:
			this.property = "Undefined";
			this.value = -1;
			break;
		}
	}
}
