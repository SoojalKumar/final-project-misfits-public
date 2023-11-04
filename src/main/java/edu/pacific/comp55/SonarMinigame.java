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
	
	private RandomGenerator rgen;
	private Font font;
	private GRect base;
	private GRect dial;
	private GLabel codeNum;
	private float angle;
	private Color gray;
	private Color blue;
	
	public void run() {
		/* TODO set colors of the two GRects
		*/
		gray = new Color(128, 128, 128);
		blue = new Color(255, 0, 0);
		rgen = RandomGenerator.getInstance();
		
		codeNum = new GLabel("" + rgen.nextInt(25), 220, 135);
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