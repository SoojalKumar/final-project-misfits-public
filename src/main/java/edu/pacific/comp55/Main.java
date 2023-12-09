package edu.pacific.comp55;
import acm.graphics.GLabel;
import acm.graphics.GRect;
import acm.graphics.GRectangle;
import acm.program.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import javax.swing.Timer;

public class Main extends GraphicsProgram {
    // Constants
    public static final int PROGRAM_HEIGHT = 720;
    public static final int PROGRAM_WIDTH = 1080;
    public static final int CENTER_X = PROGRAM_WIDTH / 2;
    public static final int CENTER_Y = PROGRAM_HEIGHT / 2;
    public static final int TICKS_PER_SECOND = 60;
    public static final GRectangle WINDOW_BOUNDS = new GRectangle(0, 0, PROGRAM_WIDTH, PROGRAM_HEIGHT);



    // Objects
    private ShipHelm shipHelm; // ShipHelm instance
    MenuManager menuManager;
    private Timer clock; // Core timer

    public void init() {
        // Setup window
        setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);
        requestFocus();
        addKeyListeners();
        addMouseListeners();

        // Initialize elements
        shipHelm = new ShipHelm(this); // Pass 'this' reference to ShipHelm constructor
        menuManager = new MenuManager(this);

        // Initialize core timer
        clock = new Timer(1000 / TICKS_PER_SECOND, this);
        clock.start();
    }

    public void run() {
    }

    public void beginGame() {
        // Setup window and add initial elements
        menuManager.loadGame();
    }

    public void addStatusBar() {
        // Assume you want some margin from the right edge of the window
        int margin = 20; // You can adjust the margin as needed

        // Calculate the X-coordinate for the right-aligned bars
        int healthBarX = PROGRAM_WIDTH - margin - ShipHelm.BAR_WIDTH; // Access BAR_WIDTH directly from ShipHelm
        int oxygenBarX = PROGRAM_WIDTH - margin - ShipHelm.BAR_WIDTH - 300;

        // Re-add health and oxygen bars to the canvas
        GRect healthBar = shipHelm.getHealthBarForeground();
        GRect oxygenBar = shipHelm.getOxygenBarForeground();

        // Set the location of the health and oxygen bars to the right side
        healthBar.setLocation(healthBarX, PROGRAM_HEIGHT - 680); // Adjust Y-coordinate as needed
        oxygenBar.setLocation(oxygenBarX, PROGRAM_HEIGHT - 680); // Adjust Y-coordinate as needed

        // Check if the bars are already on the canvas to avoid duplicates
        if (getElementAt(healthBar.getX(), healthBar.getY()) != healthBar) {
            add(healthBar);
        }
        if (getElementAt(oxygenBar.getX(), oxygenBar.getY()) != oxygenBar) {
            add(oxygenBar);
        }
    }

    public void removeStatusBar() {
        // Remove health and oxygen bars from the canvas
        remove(shipHelm.getHealthBarForeground());
        remove(shipHelm.getOxygenBarForeground());
    }
    
    public void notifyOxygenMinigameCompleted() {
        shipHelm.resetOxygenLevel();
    }
    
    public void decreaseHealth() {
        shipHelm.decreaseHealth(); // This method will be added in ShipHelm class
    }



    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clock) {
        	if (shipHelm.isOxygenDepleted()) {
                shipHelm.decreaseHealth(); // Decrease health each tick if oxygen is depleted
            }

        }
                menuManager.update();
    }

	
    @Override
	public void keyPressed(KeyEvent e) {
        menuManager.keyPressed(e);
	}

    @Override
	public void mousePressed(MouseEvent e) {
		menuManager.mousePressed(e);
	}

    @Override
    public void mouseDragged(MouseEvent e) {
        menuManager.mouseDragged(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        menuManager.mouseReleased(e);
    }
    public void gameOver() {
        // Remove all existing elements from the screen
        removeAll();

        GLabel gameOverLabel = new GLabel("Game Over");
        gameOverLabel.setFont("Arial-Bold-48");
        double x = (PROGRAM_WIDTH - gameOverLabel.getWidth()) / 2;
        double y = (PROGRAM_HEIGHT - gameOverLabel.getAscent()) / 2;
        gameOverLabel.setLocation(x, y);
        add(gameOverLabel); // Add the "Game Over" message to the screen
    }




    public static void main(String[] args) {
        new Main().start();
    }
}

