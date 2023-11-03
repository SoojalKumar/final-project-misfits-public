package edu.pacific.comp55;

public class Location {
	private int Row;
	private int Col;

	
	public Location(int row, int col) {
		Row = row;
		Col = col;
	}


	public void setRow(int Row) {
		
		this.Row = Row;
	}
	
	public void setCol(int Col) {
		
		this.Col = Col;
	}
	
	public int getRow() {
		return Row;
	}
	
	public int getCol() {
		return Col;
	}
	
	public String toString() {
		return "r" + this.Row + "c" + this.Col;
	}
}

