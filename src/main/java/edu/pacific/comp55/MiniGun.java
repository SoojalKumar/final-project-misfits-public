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
	public int ROW;
	public int COL;
	public GLine line;
	private GObject toDrag;
	private GImage fullbattery;
	private GImage chargingbattery;
	private GImage deadbattery;
	private double lastx;
	private double lasty;
	// TODO declare your instance variables here

	public void init() {
		setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);

	}

	public void run() {
		GImage gun = new GImage("images\\gun.jpg", 200 , 200);
		GImage fullbattery = new GImage("images\\fullbatteryr.jpg", 100 , 100);
		gun.setSize(convertX(10000) , convertY(10000));
		fullbattery.setSize(convertX(10000) , convertY(10000));
		add(gun);
		add(fullbattery);
		addMouseListeners();
		drawGridLines();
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
	
	@Override
	public void mousePressed(MouseEvent e) {
		if(toDrag == battery) {
	lastx = e.getX();
	lasty = e.getY();
	toDrag = getElementAt(e.getX(),e.getY());
		}
		}
	
	
	@Override
	public void mouseDragged(MouseEvent e) {
		if (toDrag != null) {
			double dx = e.getX() - lastx;
			double dy = e.getY() - lasty;
			toDrag.move(dx, dy);
			lastx = e.getX();
			lasty = e.getY();
		}
 		
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		toDrag = null;
	}
	
	
	private int convertX(double y) {
		int Row = (int) (y/cellHeight());
		return Row;
		
	}
	
	private int convertY(double x) {
		int Col = (int) (x/cellHeight());
		return Col;
		
	}
	
	
	
	private Location convertXYToLocation(double x, double y) {
		int Row = (int) (y/cellHeight());
		int Col = (int) (x/cellWidth());
		
		location = new Location(Row,Col);
		
		return location;
		
	}
	
	private void drawGridLines() {
		
		int j = 0;
		
		for(int i =0; i <= 5; i++) {
			add(line = new GLine (j,0,j,PROGRAM_HEIGHT));
			j = j + (PROGRAM_HEIGHT/5);
		}
		
		j = 0;
		
		for(int i =0; i <=5; i++) {
			add(line = new GLine (0,j,PROGRAM_WIDTH,j));
			j = j + (PROGRAM_WIDTH/5);
		}
		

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
