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
	private static final int PROGRAM_WIDTH = 500;
	private static final int PROGRAM_HEIGHT = 500;
	private static final int SCREW_SIZE = 25;
	private static final int MAX_SCREWS = 4;
	private static final int MAX_CLEAN_COUNTER = 500;
	
	private static final int SCREW_TOP_X = 212;
	private static final int SCREW_BOT_X = 452;
	private static final int SCREW_LEFT_Y = 410;
	private static final int SCREW_RIGHT_Y = 640;
	
	//private variables
	private AudioPlayer player;
	private GImage ventExterior;
	private GImage filter;
	private ArrayList<GImage> screws; //change to CenteredImage when updating models
	
	private boolean isVentOff;
	private boolean isVentClean;
	private int screwCount;
	private int cleanCounter;
	
	// Initialize toolkit with help from StackOverflow
		// https://stackoverflow.com/a/43277386
	final JFXPanel fxPanel = new JFXPanel();
	
	public OxygenMinigame(Main program) {
		super(program,PROGRAM_WIDTH,PROGRAM_HEIGHT);
		createObjects();		
	}

	//creates the "Screws" that will be manipulated throughout this minigame
	public ArrayList<GImage> createScrews() {
        ArrayList<GImage> screws = new ArrayList<GImage>() {
        	{
        		add(new GImage("images/MiniGames/oxygen/screwhead.jpeg", SCREW_LEFT_Y, SCREW_TOP_X));
        		add(new GImage("images/MiniGames/oxygen/screwhead.jpeg", SCREW_LEFT_Y, SCREW_BOT_X));
        		add(new GImage("images/MiniGames/oxygen/screwhead.jpeg", SCREW_RIGHT_Y, SCREW_TOP_X));
        		add(new GImage("images/MiniGames/oxygen/screwhead.jpeg", SCREW_RIGHT_Y, SCREW_BOT_X));
            }
        };
        for (int i = 0; i < MAX_SCREWS; i++) {
            screws.get(i).setSize(SCREW_SIZE, SCREW_SIZE);
        	push(screws.get(i));
        }
        screwCount = 4;
        return screws;
    }
	
	//checks to see if the cursor is on a screw, and begins to unscrew/screw if it is
	//unscrewed screws are set to be invisible, and screwed screws are set to be visible
	//screwCount keeps a count of total visible screws to check completion of minigame
	public void unscrewVent(GObject elem) {
		if ((elem instanceof GImage) && (!isVentOff)) {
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
				ventExterior.setLocation(PROGRAM_WIDTH/1.35, 500);
				player.stopSound("sounds/oxygenSounds", "ventExteriorMoving.mp3");
				player.playSound("sounds/oxygenSounds", "ventExteriorMoving.mp3");
				isVentOff = true;
			}
			else {
				ventExterior.setLocation(PROGRAM_WIDTH/1.35, PROGRAM_HEIGHT/2.75);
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
			} else {
				cleanCounter++;
			}
			setVentImage();
			player.playSound("sounds/oxygenSounds", "cleaningVent.wav");
			System.out.println(cleanCounter);
		}
	}
	
	public void setVentImage() {
		if ((cleanCounter > 150) && (cleanCounter < 300)) {
			filter.setImage("images/MiniGames/oxygen/mesh3.png");
		}
		else if ((cleanCounter > 301) && (cleanCounter < MAX_CLEAN_COUNTER)) {
			filter.setImage("images/MiniGames/oxygen/mesh2.png");
		}
		else if (cleanCounter >= 500) {
			filter.setImage("images/MiniGames/oxygen/mesh1.png");
		}
		filter.setSize(PROGRAM_WIDTH/1.5 - 25, PROGRAM_HEIGHT/1.5 - 25);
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
			interact();
			/*
			 * THIS IS WHERE YOU WILL ADD WHATEVER THE MINIGAME AFFECTS
			 * 
			 * 
			 * 
			 * */
		    // Notify Main class that the minigame is completed
	        program.notifyOxygenMinigameCompleted();
	    }
	}
	
	public void createShapes() {
		//initialize completion conditions
		isVentClean = false;
		
		//Initializes GImages that will be used in program
		filter = new GImage("images/MiniGames/oxygen/mesh4.png", PROGRAM_WIDTH/1.35 + 13, PROGRAM_HEIGHT/2.75 + 10);
		filter.setSize(PROGRAM_WIDTH/1.5 - 25, PROGRAM_HEIGHT/1.5 - 25);
		
		ventExterior = new GImage("images/MiniGames/oxygen/ventImage.png", PROGRAM_WIDTH/1.35, PROGRAM_HEIGHT/2.75);
		ventExterior.setSize(PROGRAM_WIDTH/1.5, PROGRAM_HEIGHT/1.5);
		
		push(filter);
		push(ventExterior);
	}
	
	public void createObjects() {
		player = AudioPlayer.getInstance();
		
		createShapes();
		screws = createScrews();
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
		GObject elem = getUIElementAt(e);
		unscrewVent(elem);
		
		if (screwCount == 0) {
			allowVentMovement(elem);
		}
	}
	
	@Override
	public void mouseDragged(MouseEvent e) {
		GObject elem = getUIElementAt(e);
		cleanFilter(elem);
	}
	
		// Testing function
    	public static void main(String[] args) {
    		Main program = new Main();
    		program.start();
    		program.menuManager.loadGame();
    		program.menuManager.loadMinigame(ShipSystems.OXYGEN);
    	}
}
