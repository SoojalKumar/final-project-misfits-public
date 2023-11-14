package edu.pacific.comp55;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;

import acm.graphics.*;
import acm.program.*;
import edu.pacific.comp55.starter.AudioPlayer;

public class OxygenMinigame extends GraphicsProgram {
	
	private GRect ventExterior;
	private GRect ventInterior;
	private GOval screws;
	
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
		
		gray = new Color(128, 128, 128);
		metallicBlue = new Color(50, 82, 123);
		
		ventExterior = new GRect(200, 100, 450, 450);
		ventExterior.setFilled(true);
		ventExterior.setColor(gray);
		
		add(ventExterior);
	}
	
	public static void main(String[] args) {
		new SonarMinigame().start();
	}
}
