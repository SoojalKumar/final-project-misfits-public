import acm.graphics.*;
import acm.program.*;
import java.awt.event.KeyEvent;

public class mainClass extends GraphicsProgram {
	public static final int PROGRAM_HEIGHT = 720;
	public static final int PROGRAM_WIDTH = 1080;

	private GLabel text;
	private static final double PLAYER_SPEED = 1.0d;
	
	public void init() {
		setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);
		requestFocus();
		addKeyListeners();
	}

	public void run() {
		text = new GLabel("Hello", 50, 50);
		add(text);
	}

	public void keyPressed(KeyEvent e) {
		// This movement logic used this StackOverflow question
		// https://stackoverflow.com/q/10907116
		int key = e.getKeyCode();
		switch (key) {
			case KeyEvent.VK_W:
				moveUp();
				break;
			case KeyEvent.VK_A:
				moveLeft();
				break;
			case KeyEvent.VK_S:
				moveDown();
				break;
			case KeyEvent.VK_D:
				moveRight();
				break;
			case KeyEvent.VK_UP:
				moveUp();
				break;
			case KeyEvent.VK_LEFT:
				moveLeft();
				break;
			case KeyEvent.VK_DOWN:
				moveDown();
				break;
			case KeyEvent.VK_RIGHT:
				moveRight();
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
