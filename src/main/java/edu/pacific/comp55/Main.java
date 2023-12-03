package edu.pacific.comp55;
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
    public MenuManager menuManager;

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

    public static void main(String[] args) {
        new Main().start();
    }
}

