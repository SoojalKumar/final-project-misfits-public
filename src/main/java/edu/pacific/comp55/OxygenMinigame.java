package edu.pacific.comp55;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import acm.graphics.*;
import edu.pacific.comp55.starter.AudioPlayer;
import javafx.embed.swing.JFXPanel;

public class OxygenMinigame extends MinigameClass {
	
	
	//constant variables
	private static final int PROGRAM_WIDTH = 800;
	private static final int PROGRAM_HEIGHT = 600;
	private static final int CIRC_SIZE = 15;
	private static final int MAX_SCREWS = 4;
	private static final int MAX_CLEAN_COUNTER = 500;
	
	private static final int SCREW_TOP_X = 165;
	private static final int SCREW_BOT_X = 425;
	private static final int SCREW_LEFT_Y = 215;
	private static final int SCREW_RIGHT_Y = 575;
	
	//private variables
	private AudioPlayer player;
	private GRect ventExterior;
	private GRect filter;
	private ArrayList<GOval> screws; //change to CenteredImage when updating models
	
	private boolean isVentOff;
	private boolean isVentClean;
	private int screwCount;
	private int cleanCounter;
	
	// Initialize toolkit with help from StackOverflow
		// https://stackoverflow.com/a/43277386
	final JFXPanel fxPanel = new JFXPanel();
	
	public OxygenMinigame(Main program) {
		super(program,PROGRAM_WIDTH,PROGRAM_HEIGHT);
		//createObjects();		//Here is where you would run the program but it completely breaks everything
	}

	//creates the "Screws" that will be manipulated throughout this minigame
	public ArrayList<GOval> createScrews() {
        ArrayList<GOval> screws = new ArrayList<GOval>() {{
            add(new GOval(SCREW_LEFT_Y, SCREW_TOP_X, CIRC_SIZE, CIRC_SIZE));
            add(new GOval(SCREW_LEFT_Y, SCREW_BOT_X, CIRC_SIZE, CIRC_SIZE));
            add(new GOval(SCREW_RIGHT_Y, SCREW_TOP_X, CIRC_SIZE, CIRC_SIZE));
            add(new GOval(SCREW_RIGHT_Y, SCREW_BOT_X, CIRC_SIZE, CIRC_SIZE));
        }};
        for (int i = 0; i < MAX_SCREWS; i++) {
            screws.get(i).setFilled(true);
            add(screws.get(i));
        }
        screwCount = 4;
        return screws;
    }
	
	//checks to see if the cursor is on a screw, and begins to unscrew/screw if it is
	//unscrewed screws are set to be invisible, and screwed screws are set to be visible
	//screwCount keeps a count of total visible screws to check completion of minigame
	public void unscrewVent(GObject elem) {
		if ((elem instanceof GOval) && (!isVentOff)) {
			for (int i = 0; i < MAX_SCREWS; i++) {
				if (elem == screws.get(i)) {
					player.stopSound("sounds/oxygenSounds", "OxygenUnscrew.wav");
					player.playSound("sounds/oxygenSounds", "OxygenUnscrew.wav");
					
					System.out.println(screws.get(i));
					
					if (screws.get(i).isVisible() == true) {
						screws.get(i).setVisible(false);
						screwCount--;
					}
					else {
						screws.get(i).setVisible(true);
						screwCount++;
						//checks completion here because putting the screws back on is the last step
						checkCompletion();
					}
				}
			}
		}
	}
	
	//operates the opening and closing of the vent exterior panel
	public void allowVentMovement(GObject elem) {
		if (elem == ventExterior) {
			if (!isVentOff) {
				ventExterior.setLocation(PROGRAM_WIDTH/4, 500);
				player.stopSound("sounds/oxygenSounds", "ventExteriorMoving.mp3");
				player.playSound("sounds/oxygenSounds", "ventExteriorMoving.mp3");
				isVentOff = true;
			}
			else {
				ventExterior.setLocation(PROGRAM_WIDTH/4, PROGRAM_HEIGHT/4);
				player.stopSound("sounds/oxygenSounds", "ventExteriorMoving.mp3");
				player.playSound("sounds/oxygenSounds", "ventExteriorMoving.mp3");
				isVentOff = false;
			}
		}
	}
	
	//handles the cleaning process of the vent filter, using a integer value that increases based on time dragged to determine
	//if the filter has been cleaned enough
	public void cleanFilter(GObject elem) {
		if ((elem == filter) && (isVentOff)) {
			if (cleanCounter > MAX_CLEAN_COUNTER) {
				isVentClean = true;
			}
			else {
				cleanCounter++;
			}
			player.playSound("sounds/oxygenSounds", "cleaningVent.wav");
			System.out.println(cleanCounter);
		}
	}
	
	//checks completion of minigame
	public void checkCompletion() {
		if ((screwCount == 4) && (isVentClean)) {
			player.stopSound("sounds/sonarSounds", "SonarCompletion.mp3");
			player.playSound("sounds/sonarSounds", "SonarCompletion.mp3");
			player.stopSound("sounds/sonarSounds", "SonarCompletion.mp3");
			player.playSound("sounds/sonarSounds", "SonarCompletion.mp3");
			System.out.println("Minigame Completed!");
				
			try { 
				TimeUnit.SECONDS.sleep(1);
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}
			/*
			 * THIS IS WHERE YOU WILL ADD WHATEVER THE MINIGAME AFFECTS
			 * 
			 * 
			 * 
			 * */
		}
	}
	
	public void createShapes() {
		//initialize completion conditions
		isVentClean = false;
		
		Color gray = new Color(128, 128, 128);
		Color metallicBlue = new Color(50, 82, 123);
		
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
		player = AudioPlayer.getInstance();
		
		createShapes();
		screws = createScrews();
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
		GObject elem = getElementAt(e.getX(), e.getY());
		unscrewVent(elem);
		
		if (screwCount == 0) {
			allowVentMovement(elem);
		}
	}
	
	@Override
	public void mouseDragged(MouseEvent e) {
		GObject elem = getElementAt(e.getX(), e.getY());
		cleanFilter(elem);
	}
	
	@Override
    public void interact() {
        program.menuManager.unloadOxygen();
    }
	
	// Testing function
    public static void main(String[] args) {
        Main program = new Main();
        program.start();
        program.menuManager.loadGame();
        program.menuManager.loadOxygen();
    }
}
