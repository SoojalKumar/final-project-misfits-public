package edu.pacific.comp55;
import acm.program.*;

import java.awt.event.MouseEvent;

import acm.graphics.*;

public class MiniGun extends GraphicsProgram {
	/**
	 * Here are all of the constants
	 */
	public static final int PROGRAM_WIDTH = 500;
	public static final int PROGRAM_HEIGHT = 500;
	public static final String lABEL_FONT = "Arial-Bold-22";
	public static final String EXIT_SIGN = "EXIT";
	public static final String IMG_FILENAME_PATH = "images/";
	public static final String IMG_EXTENSION = ".png";
	public static final String VERTICAL_IMG_FILENAME = "_vert";
	public Location location;

	public GLine line;
	// TODO declare your instance variables here

	public void init() {
		setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);

	}

	public void run() {
		GImage gun = new GImage("images\\gun.jpg", 260, 42);
		add(gun);
		addMouseListeners();
	}

	/**
	 * Another helper function/method meant to return the location given an x and y
	 * coordinate system. Use this to help you write getVehicleFromXY
	 * 
	 * @param x
	 *            x-coordinate (in pixels)
	 * @param y
	 *            y-coordinate (in pixels)
	 * @return the Location associated with that x and y
	 */
	private Location convertXYToLocation(double x, double y) {
		int Row = (int) (y/cellHeight());
		int Col = (int) (x/cellWidth());
		location = new Location(Row,Col);
		
		return location;
		
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		  System.out.println(convertXYToLocation(e.getX(),e.getY()));
		 }

	/**
	 * 
	 * @return the width (in pixels) of a single cell in the grid
	 */
	private double cellWidth() {
		
		return getWidth()/5;
	
	}

	/**
	 * 
	 * @return the height in pixels of a single cell in the grid
	 */
	private double cellHeight() {
		
		return getHeight()/5;
	}
	
	
	public static void main(String[] args) {
		new MiniGun().start();
	}
}
