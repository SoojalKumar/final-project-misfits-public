import acm.graphics.*;
import acm.program.*;

public class mainClass extends GraphicsProgram {
	public static final int PROGRAM_HEIGHT = 100;
	public static final int PROGRAM_WIDTH = 100;
	
	public void init() {
		setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);
		requestFocus();
	}

	public void run() {
		setSize(PROGRAM_WIDTH, PROGRAM_HEIGHT);
		GLabel text = new GLabel("Hello", 50, 50);
		add(text);
	}

	public static void main(String[] args) {
		System.out.println("Hello");
		new mainClass().start();
	}
}
