package edu.pacific.comp55;
import java.awt.Color;
import java.awt.event.MouseEvent;

import acm.graphics.*;
import acm.program.*;
import acm.util.RandomGenerator;

public class SonarMinigame extends GraphicsProgram {
	
	public static final int PROGRAM_WIDTH = 800;
	public static final int PROGRAM_HEIGHT = 600;
	
	private RandomGenerator rgen;
	private GRect base;
	private GRect dial;
	private GLabel codeNum;
	private float angle;
	
	public void run() {
		/* TODO set colors of the two GRects
		*/
		rgen = RandomGenerator.getInstance();
		codeNum = new GLabel("" + rgen.nextInt(25), 210, 120);
		dial = new GRect(300, 225, 250, 250);
		base = new GRect(200, 100, 450, 450);
		add(dial);
		add(base);
		add(codeNum);
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
		//TODO add dial spinning
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		//TODO stop the dial from spinning
	}
	
	public static void main(String[] args) {
		new SonarMinigame().start();
	}
}
