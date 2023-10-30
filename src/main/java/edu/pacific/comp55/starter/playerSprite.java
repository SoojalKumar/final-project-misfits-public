package edu.pacific.comp55.starter;
import acm.graphics.GImage;
import acm.graphics.GObject;
import acm.graphics.GPoint;

public class playerSprite extends GImage {

	private mainClass program;
    private double movementSpeed;
    private GPoint currentLocation;
	private double width;
	private double height;

    private boolean movingUp;
	private boolean movingLeft;
	private boolean movingDown;
	private boolean movingRight;

    public playerSprite(mainClass program, String image, double movementSpeed) {
        super(image);
		this.program = program;
        this.movementSpeed = movementSpeed;
		this.width = this.getWidth();
		this.height = this.getHeight();
    }

    public void updateLocation(boolean movingUp, boolean movingLeft, boolean movingDown, boolean movingRight) {
        currentLocation = this.getLocation();
        this.movingUp = movingUp;
        this.movingLeft = movingLeft;
        this.movingDown = movingDown;
        this.movingRight = movingRight;

		GPoint nextLoc = intendedNextLocation();
		double nextX = nextLoc.getX();
		double nextY = nextLoc.getY();

		GObject topLeft = program.getElementAt(nextX, nextY);
		GObject bottomLeft = program.getElementAt(nextX, nextY + height);
		GObject topRight = program.getElementAt(nextX + width, nextY);
		GObject bottomRight = program.getElementAt(nextX + width, nextY + height);
		
		if (!(topLeft == null || topLeft == this)) {
			return;
		}
		if (!(bottomLeft == null || bottomLeft == this)) {
			return;
		}
		if (!(topRight == null || topRight == this)) {
			return;
		}
		if (!(bottomRight == null || bottomRight == this)) {
			return;
		}
		
		this.setLocation(intendedNextLocation());
    }

    private GPoint intendedNextLocation() {
        double x = currentLocation.getX();
        double y = currentLocation.getY();

		// Null movement check using XOR operator
		if (movingUp ^ movingDown) {
			if (movingUp) {
                y -= movementSpeed;
			} else {
                y += movementSpeed;
			}
		}
		if (movingLeft ^ movingRight) {
			if (movingLeft) {
                x -= movementSpeed;
			} else {
                x += movementSpeed;
			}
		}

        return new GPoint(x, y);
    }

    
}
