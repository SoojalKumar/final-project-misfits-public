package edu.pacific.comp55;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Map.Entry;

import acm.graphics.*;
import acm.program.*;
import edu.pacific.comp55.hashmaps.Playable;

public class OxygenMinigame extends GraphicsProgram {
	
	
	//constant variables
	private static final int PROGRAM_WIDTH = 800;
	private static final int PROGRAM_HEIGHT = 600;
	private static final int CIRC_SIZE = 15;
	private static final int NUM_SCREWS = 4;
	
	private static final int SCREW_TOP_X = 165;
	private static final int SCREW_BOT_X = 425;
	private static final int SCREW_LEFT_Y = 215;
	private static final int SCREW_RIGHT_Y = 575;
	
	//private variables
	private GRect ventExterior;
	private GRect filter;
	private ArrayList<GOval> screws; //change to CenteredImage when updating models
	
	private Color gray;
	private Color metallicBlue;
	
	//creates the "Screws" that will be manipulated throughout this minigame
	public ArrayList<GOval> createScrews() {
        ArrayList<GOval> screws = new ArrayList<GOval>() {{
            add(new GOval(SCREW_LEFT_Y, SCREW_TOP_X, CIRC_SIZE, CIRC_SIZE));
            add(new GOval(SCREW_LEFT_Y, SCREW_BOT_X, CIRC_SIZE, CIRC_SIZE));
            add(new GOval(SCREW_RIGHT_Y, SCREW_TOP_X, CIRC_SIZE, CIRC_SIZE));
            add(new GOval(SCREW_RIGHT_Y, SCREW_BOT_X, CIRC_SIZE, CIRC_SIZE));
        }};
        for (int i = 0; i < NUM_SCREWS; i++) {
            screws.get(i).setFilled(true);
            add(screws.get(i));
        }
        return screws;
    }
	
	//checks on the position of the screws
	public void screwStatus(GObject elem) {
		if (elem instanceof GOval) {
			for (int i = 0; i < NUM_SCREWS; i++) {
				if (elem == screws.get(i)) {
					System.out.println(screws.get(i));
				}
			}
		}
	}
	
	public void createShapes() {
		gray = new Color(128, 128, 128);
		metallicBlue = new Color(50, 82, 123);
		
		filter = new GRect(PROGRAM_WIDTH/4, PROGRAM_HEIGHT/4, PROGRAM_WIDTH/2, PROGRAM_HEIGHT/2);
		filter.setFilled(true);
		filter.setColor(metallicBlue);
		
		ventExterior = new GRect(PROGRAM_WIDTH/4, PROGRAM_HEIGHT/4, PROGRAM_WIDTH/2, PROGRAM_HEIGHT/2);
		ventExterior.setFilled(true);
		ventExterior.setColor(gray);
		
		add(filter);
		add(ventExterior);
	}
	
	public void createObjects() {
		createShapes();
		screws = createScrews();
	}
	
	public void run() {
		createObjects();
		addMouseListeners();
	}

	
	@Override
	public void mousePressed(MouseEvent e) {
		GObject elem = getElementAt(e.getX(), e.getY());
		screwStatus(elem);
	}
	
	public static void main(String[] args) {
		new OxygenMinigame().start();
	}
}
