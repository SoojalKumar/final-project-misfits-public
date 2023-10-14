import acm.graphics.*;
import acm.program.*;
import java.awt.event.KeyEvent;

public class mainClass extends GraphicsProgram {
	public static final int PROGRAM_HEIGHT = 720;
	public static final int PROGRAM_WIDTH = 1080;

	private GLabel text;
	private static final double PLAYER_SPEED = 1.0d;

	// Track direction of movement
	private boolean movingUp;
	private boolean movingLeft;
	private boolean movingDown;
	private boolean movingRight;
	
	public void init() {
		setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);
		requestFocus();
		addKeyListeners();
	}

	public void run() {
		text = new GLabel("Hello", 50, 50);
		add(text);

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

	private void update() {
		checkMovement();
	}

	private void checkMovement() {
		// Null movement check
		if (!(movingUp && movingDown)) {
			if (movingUp) {
				moveUp();
			}
			if (movingDown) {
				moveDown();
			}
		}
		if (!(movingLeft && movingRight)) {
			if (movingLeft) {
				moveLeft();
			}
			if (movingRight) {
				moveRight();
			}
		}
	}

	
	public void keyPressed(KeyEvent e) {
		// This movement logic used this StackOverflow question
		// https://stackoverflow.com/q/10907116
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
				movingLeft = true;
				break;
			case KeyEvent.VK_RIGHT:
				movingRight = true;
				break;
			default:
				break;
		}
	}

	public void keyReleased(KeyEvent e) {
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
				movingLeft = false;
				break;
			case KeyEvent.VK_RIGHT:
				movingRight = false;
				break;
			default:
				break;
		}
	}

	private void moveUp() {
		text.translate(0, -PLAYER_SPEED);
	}
	private void moveLeft() {
		text.translate(-PLAYER_SPEED, 0);
	}
	private void moveDown() {
		text.translate(0, PLAYER_SPEED);
	}
	private void moveRight() {
		text.translate(PLAYER_SPEED, 0);
	}

	public static void main(String[] args) {
		new mainClass().start();
	}
}
