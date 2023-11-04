package edu.pacific.comp55;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import acm.graphics.*;
import acm.program.*;
import acm.util.RandomGenerator;

public class SonarMinigame extends GraphicsProgram {
	
	public static final int PROGRAM_WIDTH = 800;
	public static final int PROGRAM_HEIGHT = 600;
	
	private RandomGenerator rgen;
	private GRect base;
	private GOval dial;
	private float angle;
	
	public void run() {
		rgen = RandomGenerator.getInstance();
		dial = new GOval(300, 225, 250, 250);
		dial.setFilled(true);
		base = new GRect(200, 100, 450, 450);
		base.setFilled(true);
		add(dial);
		add(base);
	}
	
	public static void main(String[] args) {
		new SonarMinigame().start();
	}
}
