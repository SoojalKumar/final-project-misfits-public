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
	private static final int NUM_SCREWS = 4;
	
	//private variables
	private GRect ventExterior;
	private GRect ventInterior;
	private ArrayList<CenteredGOval> screws;
	
	private Color gray;
	private Color metallicBlue;

	
	public void run() {
		createObjects();
		addMouseListeners();
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
		
	}
	
	public void createObjects() {
		createColors();
		createShapes();
		
		createScrews();
	}
	
	public void createScrews() {
		ArrayList<CenteredGOval> screws = new ArrayList<CenteredGOval>();
	}
	
	public void createShapes() {
		ventExterior = new GRect(PROGRAM_WIDTH/4, PROGRAM_HEIGHT/4, PROGRAM_WIDTH/2, PROGRAM_HEIGHT/2);
		ventExterior.setFilled(true);
		ventExterior.setColor(gray);
		
		add(ventExterior);
	}
	
	public void createColors() {
		gray = new Color(128, 128, 128);
		metallicBlue = new Color(50, 82, 123);
	}
	
	public static void main(String[] args) {
		new OxygenMinigame().start();
	}
}
