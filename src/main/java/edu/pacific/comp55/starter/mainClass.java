package edu.pacific.comp55.starter;
import acm.graphics.*;
import acm.program.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class mainClass extends GraphicsProgram {
	// Constants
	public static final int PROGRAM_HEIGHT = 720;
	public static final int PROGRAM_WIDTH = 1080;
	public static final int CENTER_X = PROGRAM_WIDTH / 2;
	public static final int CENTER_Y = PROGRAM_HEIGHT / 2;

	private static final double PLAYER_SPEED = 1.0d;

	// Track direction of movement
	private boolean movingUp;
	private boolean movingLeft;
	private boolean movingDown;
	private boolean movingRight;

	// Objects
	private playerSprite player;
	private shipSprite ship;
	private GRect block;
	
	public void init() {
		// Setup window
		setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);
		requestFocus();
		addKeyListeners();
		addMouseListeners();

		// Initialize elements
		player = new playerSprite(this, "images/car.png", PLAYER_SPEED);
		ship = new shipSprite(this, "images/ship.png", 1.0d);
		block = new GRect(CENTER_X * .7, CENTER_Y * 1.2, 50, 50);
	}

	public void run() {
		// Setup window and add initial elements
		add(player, CENTER_X / 2, CENTER_Y);
		add(ship, CENTER_X, CENTER_Y);
		ship.setSize(50, 50);
		add(block);
		add(new GLine(CENTER_X, 0, CENTER_X, PROGRAM_HEIGHT));

		// Calls the update function in a loop every 10 milliseconds forever
		while (true) {
			update();

			// Sleep provided by GeeksForGeeks
			// https://www.geeksforgeeks.org/thread-sleep-method-in-java-with-examples/
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	/**
	 * Is the function that causes relevant game objects to update their position, logic, etc.
	 */
	private void update() {
		player.updateLocation(movingUp, movingLeft, movingDown, movingRight);
		ship.updateLocation();
	}
	
	/**
	 * Processes when the user presses keys on the keyboard while the graphics program is in focus.
	 * 
	 * Note: If the user presses and holds a key, the keycode will be sent repeatedly.
	 */
	public void keyPressed(KeyEvent e) {
		// This movement logic used this StackOverflow question
		// https://stackoverflow.com/q/10907116
		// System.out.println(e);
		int key = e.getKeyCode();
		switch (key) {
			case KeyEvent.VK_W:
				movingUp = true;
				break;
			case KeyEvent.VK_A:
				movingLeft = true;
				break;
			case KeyEvent.VK_S:
				movingDown = true;
				break;
			case KeyEvent.VK_D:
				movingRight = true;
				break;
			case KeyEvent.VK_UP:
				movingUp = true;
				break;
			case KeyEvent.VK_LEFT:
				movingLeft = true;
				break;
			case KeyEvent.VK_DOWN:
				movingDown = true;
				break;
			case KeyEvent.VK_RIGHT:
				movingRight = true;
				break;
			default:
				break;
		}
	}

	/**
	 * Processes when the user releases keys on the keyboard while the graphics program is in focus.
	 * 
	 * Note: If the user unfocuses the window and releases a key, this function will not detect the key being released.
	 */
	public void keyReleased(KeyEvent e) {
		// System.out.println(e);
		int key = e.getKeyCode();
		switch (key) {
			case KeyEvent.VK_W:
				movingUp = false;
				break;
			case KeyEvent.VK_A:
				movingLeft = false;
				break;
			case KeyEvent.VK_S:
				movingDown = false;
				break;
			case KeyEvent.VK_D:
				movingRight = false;
				break;
			case KeyEvent.VK_UP:
				movingUp = false;
				break;
			case KeyEvent.VK_LEFT:
				movingLeft = false;
				break;
			case KeyEvent.VK_DOWN:
				movingDown = false;
				break;
			case KeyEvent.VK_RIGHT:
				movingRight = false;
				break;
			default:
				break;
		}
	}

	/**
	 * Function that is run when the user clicks inside of the window
	 */
	@Override
	public void mousePressed(MouseEvent e) {
		GPoint location = new GPoint(e.getX(), e.getY());
		ship.setTargetLocation(location);
	}

	public static void main(String[] args) {
		new mainClass().start();
	}
}
