package edu.pacific.comp55;
import acm.graphics.*;
import acm.program.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.Timer;

public class Main extends GraphicsProgram {
    // Constants
    public static final int PROGRAM_HEIGHT = 720;
    public static final int PROGRAM_WIDTH = 1080;
    public static final int CENTER_X = PROGRAM_WIDTH / 2;
    public static final int CENTER_Y = PROGRAM_HEIGHT / 2;
    public static final int TICKS_PER_SECOND = 60;

    // Objects
    public MenuManager menuManager;

    // Obstacle list and timer
    // private ArrayList<Obstacle> obstacles;

    // Core timer
    private Timer clock;

    public void init() {
        // Setup window
        setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);
        requestFocus();
        addKeyListeners();
        addMouseListeners();

        // Initialize elements
        menuManager = new MenuManager(this);

        // Initialize obstacle list and timer
        // obstacles = new ArrayList<>();
        // obstacleTimer = new Timer(4000, this); // Adjust time interval as needed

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

    // Pass events to be handled by the menuManager
    public void actionPerformed(ActionEvent e) {
        menuManager.update();
    //     if (e.getSource() == obstacleTimer) {
    //         // Create a new obstacle only if the number of existing obstacles is below a certain threshold
    //         if (obstacles.size() < 5) { // Example: maximum of 5 obstacles
    //             Obstacle newObstacle = new Obstacle(this, ship, 1.0d); // Adjust speed as needed
    //             obstacles.add(newObstacle);
    //         }
    //     } else if (e.getSource() == clock) {
    //         ship.updateLocation();
    //         player.animate();
    //         for (Obstacle obstacle : obstacles) {
    //             obstacle.update();
    //         }
    //     }
    }
	
	public void keyPressed(KeyEvent e) {
        menuManager.keyPressed(e);
	}
	@Override
	public void mousePressed(MouseEvent e) {
		menuManager.mousePressed(e);
	}

    public void mouseDragged(MouseEvent e) {
        menuManager.mouseDragged(e);
    }

    public static void main(String[] args) {
        new Main().start();
    }
}

