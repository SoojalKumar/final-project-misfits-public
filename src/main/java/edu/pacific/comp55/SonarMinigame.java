package edu.pacific.comp55;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import acm.graphics.*;
import acm.program.*;
import acm.util.RandomGenerator;

public class SonarMinigame extends GraphicsProgram {
	
	public static final int PROGRAM_WIDTH = 800;
	public static final int PROGRAM_HEIGHT = 600;
	public static final double ROTATION_SPEED = 3.0; //adjust as needed
	
	private RandomGenerator rgen;
	private int completionVal;
	private int currentVal;
	private boolean mousePressed;
	
	private GRect base;
	private GRect dial;
	private GLabel codeNum;
	private Color gray;
	private Color blue;
	
	
	public void run() {
		createObjects();
		addMouseListeners();
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
		mousePressed = true;
		if (e.getID() == MouseEvent.MOUSE_PRESSED) { //checks if the current MouseEvent is still a mouse press
			while ((e.getButton() == MouseEvent.BUTTON1) && (mousePressed == true)) { //continues the while loop as long as left mouse is held down
				dial.rotate(ROTATION_SPEED);
				currentVal++;
				checkCompletion();
            }
        }
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		mousePressed = false;
	}
	
	public void checkCompletion() {
		if (currentVal == completionVal) {
			System.exit(0);
		}
	}
	
	public void createObjects() {
		mousePressed = false;
		
		gray = new Color(128, 128, 128);
		blue = new Color(255, 0, 0);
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
		
		add(base);
		add(dial);
		add(codeNum);
	}

	public static void main(String[] args) {
		new SonarMinigame().start();
	}
}