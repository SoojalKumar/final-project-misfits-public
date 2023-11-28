package edu.pacific.comp55;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import acm.graphics.*;
import acm.program.*;

public class OxygenMinigame extends GraphicsProgram {
	
	
	//constant variables
	private static final int PROGRAM_WIDTH = 800;
	private static final int PROGRAM_HEIGHT = 600;
	private static final int CIRC_SIZE = 15;
	private static final int NUM_SCREWS = 4;
	
	private static final int SCREW_TOP_X = 170;
	private static final int SCREW_BOT_X = 430;
	private static final int SCREW_LEFT_Y = 220;
	private static final int SCREW_RIGHT_Y = 580;
	
	//private variables
	private GRect ventExterior;
	private GRect ventInterior;
	private ArrayList<CenteredGOval> screws; //change to CenteredImage when updating models
	
	private Color gray;
	private Color metallicBlue;

	
	public void run() {
		createObjects();
		addMouseListeners();
	}

	
	public void createObjects() {
		createShapes();
		createScrews();
	}
	
	public ArrayList<CenteredGOval> createScrews() {
		ArrayList<CenteredGOval> screws = new ArrayList<CenteredGOval>() {{
			add(new CenteredGOval(CIRC_SIZE, CIRC_SIZE));
			add(new CenteredGOval(CIRC_SIZE, CIRC_SIZE));
			add(new CenteredGOval(CIRC_SIZE, CIRC_SIZE));
			add(new CenteredGOval(CIRC_SIZE, CIRC_SIZE));
		}};
		screws.get(0).setLocation(SCREW_LEFT_Y, SCREW_TOP_X);
		screws.get(1).setLocation(SCREW_LEFT_Y, SCREW_BOT_X);
		screws.get(2).setLocation(SCREW_RIGHT_Y, SCREW_TOP_X);
		screws.get(3).setLocation(SCREW_RIGHT_Y, SCREW_BOT_X);
		for (int i = 0; i < NUM_SCREWS; i++) {
			add(screws.get(i));
			screws.get(i).setFilled(true);
		}
		return screws;
	}
	
	public void createShapes() {
		gray = new Color(128, 128, 128);
		metallicBlue = new Color(50, 82, 123);
		
		ventExterior = new GRect(PROGRAM_WIDTH/4, PROGRAM_HEIGHT/4, PROGRAM_WIDTH/2, PROGRAM_HEIGHT/2);
		ventExterior.setFilled(true);
		ventExterior.setColor(gray);
		
		add(ventExterior);
	}
	
	
	@Override
	public void mousePressed(MouseEvent e) {
		
	}
	
	public static void main(String[] args) {
		new OxygenMinigame().start();
	}
}
