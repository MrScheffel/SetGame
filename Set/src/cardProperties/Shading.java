/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The shading class assigns a shading to property.
 * 0 = Blank, 1 = Striped, 2 = Full
 * Default sets value to -1 and color to "Undefined"
 */

package cardProperties;

public class Shading extends CardProperty {
	public Shading() {
		super();
	}
	
	/**
	 * Creates a shading object for a card.
	 * @param value is an int value to specify the type of shading..
	 */
	public Shading(int value) {
		this.value = value;
		
		switch (value) {
		case 0:
			this.property = "Blank";
			break;
		case 1:
			this.property = "Striped";
			break;
		case 2:
			this.property = "Full";
			break;
		default:
			this.property = "Undefined";
			this.value = -1;
			break;
		}
	}
}
