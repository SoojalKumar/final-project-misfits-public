package edu.pacific.comp55;
import acm.program.*;

import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import javax.swing.Timer;
import acm.program.GraphicsProgram;
import acm.graphics.*;
import java.awt.event.*;
public class MiniGun extends MinigameClass{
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
	public Location gunlocation;
	public Location charginglocation;
	public int ROW;
	public int COL;
	public GLine line;
	private GObject toDrag;
	private GObject check;
	private GImage fullbattery;
	private GImage chargingbattery;
	private GImage deadbattery;
	private GImage gun;
	private GImage charger;
	private double lastx;
	private double lasty;
	private boolean loaded;
//	public Timer someTimerVar = new Timer(1000, this);
	boolean Add_full_battery = false;
	boolean Add_dead_battery = false;
	
	// TODO declare your instance variables here
	
	public MiniGun(Main program) {
		super(program,PROGRAM_WIDTH,PROGRAM_HEIGHT);
	}


	public void run() {
		gun = new GImage("images\\gun.jpg", 300 , 200);
		gunlocation = convertXYToLocation(gun.getX(), gun.getY());
		fullbattery = new GImage("images\\fullbatteryr.png", 100 , 100);
		deadbattery = new GImage("images\\deadbattery.png", 200 , 100);
		charger = new GImage ("images\\pixil-frame-0.png", 100 , 200);
		charginglocation = convertXYToLocation(charger.getX(), charger.getY());
		gun.setSize(convertX(10000) , convertY(10000));
		fullbattery.setSize(convertX(10000) , convertY(10000));
		deadbattery.setSize(convertX(10000) , convertY(10000));
		charger.setSize(convertX(10000) , convertY(10000));
		add(gun);
		add(fullbattery);
		add(charger);
//		addMouseListeners();
//		addKeyListeners();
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
		lastx = e.getX();
		lasty = e.getY();
		toDrag = getElementAt(e.getX(),e.getY());
		check = getElementAt(e.getX(),e.getY());
		System.out.println(toDrag);

	}
		
	
	
	@Override
	public void mouseDragged(MouseEvent e) {
		
		if (toDrag == fullbattery || (toDrag == deadbattery)) {
			double dx = e.getX() - lastx;
			double dy = e.getY() - lasty;
			toDrag.move(dx, dy);
			lastx = e.getX();
			lasty = e.getY();
		}
 		
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		location = convertXYToLocation(e.getX(),e.getY());
	if (check == fullbattery) {
		if (location.equals(gunlocation)) {
			if (loaded==false) {
			loadedgun();
			remove(fullbattery);
			
			}
			
		}
	}
		else if (check == deadbattery) {
			if ((location.equals(charginglocation))) {
			remove(deadbattery);
			
//			someTimerVar.setInitialDelay(2000);
//			someTimerVar.start();
			if (Add_dead_battery == false) {
			add(fullbattery);
			Add_dead_battery  = true;
			}

		}
//			someTimerVar.stop(); 
		}
	}
	
	
	 public void actionPerformed(ActionEvent e) {
		if (loaded = true) {
		
		if (Add_dead_battery) {
		 add(deadbattery);
		 Add_dead_battery = false;
		}
		 loaded = false;
//		 someTimerVar.stop(); 
		 }
		 
		 
	 }
	
	
	
	 @Override
	    public void interact() {
	        program.menuManager.unloadMiniGun();
	    }
	 

	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		if (loaded == true) {
		switch (key) {
			case KeyEvent.VK_SPACE:
			loaded = false;
			Add_dead_battery  = true;
//			someTimerVar.setInitialDelay(2000);
//			someTimerVar.start(); 
		}
	}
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
	
//	@Override
//	public void mouseClicked(MouseEvent e) {
//		  System.out.println(convertXYToLocation(e.getX(),e.getY()));
//		  
//		 }

	/**
	 * 
	 * @return the width (in pixels) of a single cell in the grid
	 */
	private double cellWidth() {
		
		return PROGRAM_WIDTH/5;
	
	}

	/**
	 * 
	 * @return the height in pixels of a single cell in the grid
	 */
	private double cellHeight() {
		
		return PROGRAM_HEIGHT/5;
	}
	
	public boolean loadedgun() {
		if (check == deadbattery) {
			loaded = false;
			System.out.println(loaded);
			
		}
		else {
		loaded = true;	
		System.out.println(loaded);
		}
		return loaded;
	}
	
	
	public static void main(String[] args) {
		  Main program = new Main();
	        program.start();
	        program.menuManager.loadGame();
	        program.menuManager.loadMiniGun();
	}
}
