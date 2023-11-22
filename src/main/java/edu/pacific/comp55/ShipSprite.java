package edu.pacific.comp55;
import acm.graphics.GImage;
import acm.graphics.GPoint;
import java.lang.Math;

public class ShipSprite extends CenteredImageClass {

	private static final String IMAGE_STRING = "images/SpaceShip/Main Ship - Base - Full health.png";
	private Main program;
    private double movementSpeed;
    private GPoint currentLocation;
	private GPoint targetLocation;

	private boolean initialUpdate = true;
	private GImage image;

    public ShipSprite(Main program, double movementSpeed) {
        super(IMAGE_STRING);
		this.program = program;
        this.movementSpeed = movementSpeed;
    }

	/**
	 * Runs once the first time updateLocation is called.
	 */
	private void setInitialTarget() {
		// Set the ship's target location to it's initial position
		GPoint target = this.getLocation();
		setTargetLocation(target);
	}

    public void updateLocation() {

		// Used to initialize the starting target location as the sprite's
		// current location
		if (initialUpdate) {
			setInitialTarget();
			initialUpdate = false;
		}

        currentLocation = this.getLocation();

		// Use trigonometry to move ship in a straight line at
		// a constant speed towards the target location

		double currentX = currentLocation.getX();
		double currentY = currentLocation.getY();
		double targetX = targetLocation.getX();
		double targetY = targetLocation.getY();
		double diffX = targetX - currentX;
		double diffY = targetY - currentY;

		// Do not change position if close enough to the target point
		if (Math.sqrt(diffX * diffX + diffY * diffY) < (movementSpeed + 1)) {
			return;
		}

        double angle = Math.atan2(diffY, diffX);
		double moveX = Math.cos(angle) * this.movementSpeed;
		double moveY = Math.sin(angle) * this.movementSpeed;

		this.setLocation(currentX + moveX, currentY + moveY);
    }

	public void setTargetLocation(GPoint location) {
		this.targetLocation = location;
	}
}
