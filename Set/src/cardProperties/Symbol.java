/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The Symbol class assigns a symbol to property.
 * 0 = Oval, 1 = Diamond, 2 = Squiggle
 * Default sets value to -1 and color to "Undefined"
 */

package cardProperties;

public class Symbol extends CardProperty {
	public Symbol() {
		super();
	}
	
	/**
	 * Creates a Symbol object for a card.
	 * @param value is an int value to specify the type of Symbol.
	 */
	public Symbol(int value) {
		this.value = value;
		
		switch (value) {
		case 0:
			this.property = "Oval";
			break;
		case 1:
			this.property = "Diamond";
			break;
		case 2:
			this.property = "Squiggle";
			break;
		default:
			this.property = "Undefined";
			this.value = -1;
			break;
		}
	}
}
