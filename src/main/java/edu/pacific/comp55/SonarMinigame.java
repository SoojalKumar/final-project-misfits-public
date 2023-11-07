package edu.pacific.comp55;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;

import javax.swing.Timer;

import acm.graphics.*;
import acm.program.*;
import acm.util.RandomGenerator;

public class SonarMinigame extends GraphicsProgram {
	
	public static final int PROGRAM_WIDTH = 800;
	public static final int PROGRAM_HEIGHT = 600;
	public static final int MS = 50;
	public static final double ROTATION_SPEED = 3.0; //adjust as needed
	
	private RandomGenerator rgen;
	private int completionVal;
	private int currentVal;
	private boolean mousePressed;
	private Timer spin; // FOR NATHAN - might be better to link the timers when you merge everything together
	
	private GRect base;
	private GRect dial;
	private GOval completionButton;
	private GLabel codeNum;
	private Color gray;
	private Color blue;
	private Color red;
	
	
	public void run() {
		createObjects();
		addMouseListeners();
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
		mousePressed = true;
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		mousePressed = false;
	}
	
	
	public void actionPerformed(ActionEvent e) {
		if (currentVal > 25) {
			currentVal = 0;
		}
		if (mousePressed == true) {
			currentVal++;
			System.out.println(completionVal);
			dial.rotate(ROTATION_SPEED);
		}
	}
	
	public void checkCompletion() {
		if (currentVal == completionVal) {
			//System.exit(0);
		}
	}
	
	public void createObjects() {
		mousePressed = false;
		spin = new Timer(MS, this);
		spin.start();
		
		currentVal = 0;
		
		gray = new Color(128, 128, 128);
		blue = new Color(0, 0, 255);
		red = new Color(255, 0, 0);
		rgen = RandomGenerator.getInstance();
		completionVal = rgen.nextInt(25);
		
		codeNum = new GLabel("" + completionVal, 220, 135);
		codeNum.setFont(new Font("Dialog", Font.BOLD, 30));
		
		base = new GRect(200, 100, 450, 450);
		base.setFilled(true);
		base.setColor(gray);
		
		dial = new GRect(300, 200, 250, 250);
		dial.setFilled(true);
		dial.setColor(blue);
		
		completionButton = new GOval(215, 150, 50, 50);
		completionButton.setFilled(true);
		completionButton.setColor(red);
		
		add(base);
		add(dial);
		add(codeNum);
		add(completionButton);
	}

	public static void main(String[] args) {
		new SonarMinigame().start();
	}
}