package edu.pacific.comp55;
import java.awt.*;
import java.awt.Font;
import java.awt.event.*;

import acm.graphics.*;
import acm.util.RandomGenerator;
import edu.pacific.comp55.starter.AudioPlayer;
import javafx.embed.swing.JFXPanel;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class SonarMinigame extends MinigameClass {
	
	private static final int PROGRAM_WIDTH = 800;
	private static final int PROGRAM_HEIGHT = 600;
	private static final int DIAL_CENTER_Y = 320;
	private static final int DIAL_CENTER_X = 410;
	private static final double ROTATION_SPEED = -10; //adjust as needed
	
	private RandomGenerator rgen;
	private AudioPlayer player;
	private int completionVal;
	private int currentVal;
	private boolean mousePressed; 
	
	private GRect base;
	private GOval outline;
	private GImage dial;
	private GOval completionButton;
	private GLabel codeNum;
	
	// Initialize toolkit with help from StackOverflow
	// https://stackoverflow.com/a/43277386
	final JFXPanel fxPanel = new JFXPanel();
	
	public SonarMinigame(Main program) {
		super(program,PROGRAM_WIDTH,PROGRAM_HEIGHT);
		//createObjects();          //Here is where you would run the program but it completely breaks everything
	}
	
	//mousePressed and Released simply handle boolean values for ActionPerformed to use
	@Override
	public void mousePressed(MouseEvent e) {
		if (getElementAt(e.getX(), e.getY()) == outline) {
			mousePressed = true;
		}
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		mousePressed = false;
	}
	
	//mouseClicked is only used when players click on the big red button to test completion
	@Override
	public void mouseClicked(MouseEvent e) {
		if (getElementAt(e.getX(), e.getY()) == completionButton) { 
			checkCompletion();
		}
	}
	
	//actionPerformed (update) handles the dial rotation and keeps track of the dial location via an integer value
	@Override
	public void update() {
		if (mousePressed) { 
			if (currentVal >= 35) { //modulus 50 for the dial value
				currentVal = 0;
			}
			else {
				currentVal++;
			}
			player.playSound("sounds/sonarSounds", "SonarLockClick.wav");
			rotation();
		}
	}
	
	@Override
    public void interact() {
        program.menuManager.unloadSonar();
    }
	
	public void checkCompletion() {
		//checks to make sure players mouse is on the button and the correct dial range option is selected
		if ((currentVal > completionVal - 3) && (currentVal < completionVal + 3)) {
			player.stopSound("sounds/sonarSounds", "SonarCompletion.mp3");
			player.playSound("sounds/sonarSounds", "SonarCompletion.mp3");
			System.out.println("Minigame Completed!");
			
			//has the program sleep for a second to play completion sound
			//https://stackoverflow.com/questions/24104313/how-do-i-make-a-delay-in-java
			try { 
				TimeUnit.SECONDS.sleep(1);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			/*
			 * THIS IS WHERE YOU WILL ADD WHATEVER THE MINIGAME AFFECTS
			 * 
			 * 
			 * 
			 * */
		}
		else { //if the dial is on the wrong value
			System.out.println("Wrong dial value");
			player.stopSound("sounds/sonarSounds", "SonarFailure.mp3");
			player.playSound("sounds/sonarSounds", "SonarFailure.mp3");
		}
	}
	
	public void rotation() { 
		// rotates the dial
		System.out.println(currentVal); 
		dial.rotate(ROTATION_SPEED);
	}
	
	public void createLabels() {
		//Display the required number to find
		codeNum = new GLabel("" + completionVal, 220, 135);
		codeNum.setFont(new Font("Dialog", Font.BOLD, 30));
		
		//create numbers that represents the dials location
		ArrayList<GLabel> dialNumbers = new ArrayList<GLabel>() {{
			add(new GLabel("" + 00, DIAL_CENTER_X, DIAL_CENTER_Y - 165)); //top most
			add(new GLabel("" + 05, DIAL_CENTER_X + 125, DIAL_CENTER_Y - 125));//top-right
			add(new GLabel("" + 10, DIAL_CENTER_X + 170, DIAL_CENTER_Y)); //right most
			add(new GLabel("" + 15, DIAL_CENTER_X + 125, DIAL_CENTER_Y + 125));//bottom-right
			add(new GLabel("" + 20, DIAL_CENTER_X, DIAL_CENTER_Y + 170)); //bottom most
			add(new GLabel("" + 25, DIAL_CENTER_X - 125, DIAL_CENTER_Y + 125));//bottom-left
			add(new GLabel("" + 30, DIAL_CENTER_X - 170, DIAL_CENTER_Y)); //left most
			add(new GLabel("" + 35, DIAL_CENTER_X - 125, DIAL_CENTER_Y - 125));//top-left
		}};
		
		
		for (int i = 0; i < dialNumbers.size(); i++ ) {
			dialNumbers.get(i).setFont(new Font("Dialog", Font.BOLD, 20));
			add(dialNumbers.get(i));
		}
		add(codeNum);
	}
	
	public void createObjects() {
		//Boolean that represent if mouse is pressed, and currentVal represents placement of dial
		mousePressed = false;
		currentVal = 15;
		
		//audio player
		player = AudioPlayer.getInstance();
		
		//Colors for GImages, will be deleted when GImages are found
		Color gray = new Color(128, 128, 128);
		Color red = new Color(255, 0, 0);
		
		//random number generator for dial completion value divisible by 5
		rgen = RandomGenerator.getInstance();
		completionVal = rgen.nextInt(35);
		while ((completionVal % 5 != 0) && (completionVal != 0)) {
			completionVal = rgen.nextInt(35);
		}
		
		//Next three are shapes that represent the minigame area. Will be replaced
		base = new GRect(200, 100, 450, 450);
		base.setFilled(true);
		base.setColor(gray);
		
		dial = new GImage("images/MiniGames/SafeDial.png", 315, 200);
		dial.setSize(100, 100);
		dial.setLocation(PROGRAM_WIDTH/1.9, PROGRAM_HEIGHT/1.9);
		
		completionButton = new GOval(215, 150, 50, 50);
		completionButton.setFilled(true);
		completionButton.setColor(red);
		
		outline = new GOval((PROGRAM_WIDTH / 1.9) - 150, (PROGRAM_HEIGHT / 1.9) - 150, 300, 300);
		
		add(base);
		add(dial);
		add(outline);
		createLabels();
		add(completionButton);
	}
	
	// Testing function
    public static void main(String[] args) {
        Main program = new Main();
        program.start();
        program.menuManager.loadGame();
        program.menuManager.loadSonar();
    }
}