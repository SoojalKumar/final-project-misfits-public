package edu.pacific.comp55;

import java.awt.event.KeyEvent;

import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.Timer;  // Correct import for javax.swing.Timer

import acm.graphics.*;
import java.awt.event.*;
public class MiniGun extends MinigameClass{
	/**
	 * Here are all of the constants
	 */
	public static final int PROGRAM_WIDTH = 500;
	public static final int PROGRAM_HEIGHT = 500;
	public static final String lABEL_FONT = "Arial-Bold-22";
	public static final String EXIT_SIGN = "EXIT";
	public static final String IMG_FILENAME_PATH = "images/";
	public static final String IMG_EXTENSION = ".png";
	public static final String VERTICAL_IMG_FILENAME = "_vert";
	public Location location;
	public Location gunlocation;
	public Location charginglocation;
	public int ROW;
	public int COL;
	public GLine line;
	private GObject toDrag;
	private GObject check;
	private GImage fullbattery;
	private GImage chargingbattery;
	private GImage deadbattery;
	private GImage gun;
	private GImage charger;
	private GImage background;
	private double lastx;
	private double lasty;
	private boolean loaded;
//	public Timer someTimerVar = new Timer(1000, this);
	boolean Add_full_battery = false;
	boolean Add_dead_battery = false;
    private boolean gunLoaded = false;
    private boolean chargerOccupied = false;
    private Timer chargeTimer;  // Correct Timer type
    private ArrayList<Projectile> projectiles; // Add this as a class member to store active projectiles

	// TODO declare your instance variables here
	
    public MiniGun(Main program) {
        super(program, PROGRAM_WIDTH, PROGRAM_HEIGHT);
        projectiles = new ArrayList<>(); // Initialize the projectiles list
        run();
    }

	private boolean nearObject(GObject obj1, GObject obj2) {
	    final double threshold = 50; // Define a threshold for 'nearness'
	    double dx = obj1.getX() - obj2.getX();
	    double dy = obj1.getY() - obj2.getY();
	    double distance = Math.sqrt(dx * dx + dy * dy);
	    return distance < threshold;
	}



	public void run() {
		background = new GImage("images/mbackground.png", 290 , 110);
		gun = new GImage("images/gun.jpg", 600 , 250);
		gunlocation = convertXYToLocation(gun.getX(), gun.getY());
		fullbattery = new GImage("images/fullbatteryr.png", 450 , 250);
		deadbattery = new GImage("images/deadbattery.png", 600 , 270);
		charger = new GImage ("images/pixil-frame-0.png", 300 , 250);
		charginglocation = convertXYToLocation(charger.getX(), charger.getY());
		background.setSize(convertX(50000) , convertY(50000));
		gun.setSize(convertX(10000) , convertY(10000));
		fullbattery.setSize(convertX(10000) , convertY(10000));
		deadbattery.setSize(convertX(10000) , convertY(10000));
		charger.setSize(convertX(10000) , convertY(10000));
		push(background);
		push(gun);
		push(fullbattery);
		push(charger);
		

		drawGridLines();
	}

	
	@Override
	public void mousePressed(MouseEvent e) {
		lastx = e.getX();
		lasty = e.getY();
		toDrag = getUIElementAt(e);
		check = getUIElementAt(e);
		System.out.println(toDrag);
        GObject clickedObject = getElementAt(new GPoint(e.getX(), e.getY()));
        if (clickedObject == fullbattery || clickedObject == deadbattery) {
            toDrag = clickedObject;
            lastx = e.getX();
            lasty = e.getY();
        }
    }
	
	
    @Override
    public void mouseDragged(MouseEvent e) {
        if (toDrag != null) {
            double dx = e.getX() - lastx;
            double dy = e.getY() - lasty;
            toDrag.move(dx, dy);
            lastx = e.getX();
            lasty = e.getY();
        }
    }
	
 // In MiniGun class

    @Override
    public void mouseReleased(MouseEvent e) {
        if (toDrag != null) {
            // When full battery is dragged to gun
            if (toDrag == fullbattery && nearObject(toDrag, gun) && !gunLoaded) {
                remove(fullbattery); // Remove full battery from the scene
                gunLoaded = true; // Indicate that the gun is loaded
                ejectDeadBattery(); // Eject dead battery from the gun
            }
            // When dead battery is dragged near the charger
            else if (toDrag == deadbattery && nearObject(toDrag, charger)) {
                startChargingDeadBattery(); // Start charging dead battery
            }
            toDrag = null;
        }
    }


    private void ejectDeadBattery() {
        // Eject dead battery from the gun
        deadbattery.setLocation(gun.getX() + gun.getWidth(), gun.getY());
        add(deadbattery); // Add dead battery to the scene
        chargerOccupied = false; // Indicate charger is available
    }


    private void startChargingDeadBattery() {
        remove(deadbattery); // Remove dead battery from the scene
        
        // Set up a timer for 5 seconds to simulate charging time
        chargeTimer = new Timer(5000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placeChargedBattery();
            }
        });
        chargeTimer.setRepeats(false); // Ensure the timer only fires once
        chargeTimer.start();
    }

    private void placeChargedBattery() {
        fullbattery.setLocation(charger.getX(), charger.getY());
        add(fullbattery); // Add the charged battery to the scene
        gunLoaded = false; // The gun will need a new battery
    }


    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_SPACE && gunLoaded) { // Check if space is pressed and gun is loaded
            GPoint gunEndPoint = new GPoint(gun.getX() + gun.getWidth(), gun.getY() + gun.getHeight() / 2); // Adjust this to the gun's barrel end point
            Projectile projectile = new Projectile(IMG_FILENAME_PATH + "Main ship weapon - Projectile - Rocket.png");
            projectile.setLocation(gunEndPoint); // Set starting location at the gun's end
            projectile.setDirectionTowards(new GPoint(gunEndPoint.getX(), 0)); // For example, shooting upwards
            projectile.setSpeed(10); // Set the projectile's speed
            projectiles.add(projectile); // Add the projectile to the list
            program.add(projectile); // Add the projectile to the game
            gunLoaded = false; // Set gun to unloaded after shooting
        }
    }
	
    @Override
    public void update() {
        ArrayList<Projectile> toRemove = new ArrayList<>();
        for (Projectile projectile : projectiles) {
            projectile.update(); // Update each projectile's position
            if (!projectile.isOverlappingWindow()) { // Check if the projectile is still within the game window
                toRemove.add(projectile); // Add to the removal list if it's out of bounds
            }
        }

        // Remove any projectiles that have gone out of bounds
        for (Projectile projectile : toRemove) {
            projectiles.remove(projectile);
            program.remove(projectile);
        }

		     // Check if the gun is loaded with a charged battery
		     if (gunLoaded) {
		         // Eject the dead battery automatically
		         if (!chargerOccupied) {
		             // Position where the dead battery should appear
		             double deadBatteryX = gun.getX() + gun.getWidth();
		             double deadBatteryY = gun.getY();

		             // Set the position of the dead battery and add it to the screen
		             deadbattery.setLocation(deadBatteryX, deadBatteryY);
		             push(deadbattery);

		             // The charger is now ready to receive the dead battery
		             chargerOccupied = true;
		         }
		     }
		 
		if (loaded = true) {
			push(deadbattery);
//		if (Add_dead_battery) {
//		 push(deadbattery);
//		 Add_dead_battery = false;
//		}
		 loaded = false;
//		 someTimerVar.stop(); 
		 }
	 }		
		 
		 
	private int convertX(double y) {
		int Row = (int) (y/cellHeight());
		return Row;
		
	}
	
	private int convertY(double x) {
		int Col = (int) (x/cellHeight());
		return Col;
		
	}
	
	
	
	
	
	private Location convertXYToLocation(double x, double y) {
		int Row = (int) (y/cellHeight());
		int Col = (int) (x/cellWidth());
		
		location = new Location(Row,Col);
		
		return location;
		
	}
	
	private void drawGridLines() {
//		int j = 290;
//		while (j <= 790) {
//		push(line = new GLine (290 + j,110,290 + j,610));
//		j = j + 100;
//		}
		
//		int j = 0;
//        double offsetX = PROGRAM_WIDTH / 2;
//        double offsetY = PROGRAM_HEIGHT / 2;
//        double x = Main.CENTER_X - offsetX;
//        double y = Main.CENTER_Y - offsetY;
//		
//		for(int  y=0; y <= 500; y++) {
//			y = y + 100
//			push(line = new GLine (300 + y,110,y,PROGRAM_HEIGHT));
//			y = y + (PROGRAM_HEIGHT/5);
//			
//		}
		
//		j = 0;
		
//		for(int i =0; i <=5; i++) {
//			push(line = new GLine (x,x,PROGRAM_WIDTH,x));
//			x = x + (PROGRAM_WIDTH/5);
//		}
		

	}
	
//	@Override
//	public void mouseClicked(MouseEvent e) {
//		  System.out.println(convertXYToLocation(e.getX(),e.getY()));
//		  
//		 }

	/**
	 * 
	 * @return the width (in pixels) of a single cell in the grid
	 */
	private double cellWidth() {
		
		return PROGRAM_WIDTH/5;
	
	}

	/**
	 * 
	 * @return the height in pixels of a single cell in the grid
	 */
	private double cellHeight() {
		
		return PROGRAM_HEIGHT/5;
	}
	
	public boolean loadedgun() {
		if (check == deadbattery) {
			loaded = false;
			System.out.println(loaded);
			
		}
		else {
		loaded = true;	
		System.out.println(loaded);
		}
		return loaded;
	}
	
	// for testing purposes
	public static void main(String[] args) {
		  Main program = new Main();
	        program.start();
	        program.menuManager.loadGame();
	        program.menuManager.loadMinigame(ShipSystems.MINIGUN);
	}
}
