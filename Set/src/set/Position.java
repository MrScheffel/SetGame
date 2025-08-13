/*
 * Curtis Scheffel
 * Set Game - Created 8/2/24
 * The Position class is basically a duple representing the coordinates of a card on the board.
 */

package set;

public class Position {
	private int row;
	private int col;
	
	public Position() {
		row = 0;
		col = 0;
	}
	
	/**
	 * TODO: catch out of bounds errors here.
	 * @param row 
	 * @param col
	 */
	public Position(int row, int col) {
		this.row = row;
		this.col = col;
	}
	
	public int getRow() {
		return row;
	}
	
	public int getCol() {
		return col;
	}
}
