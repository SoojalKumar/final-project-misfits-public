package edu.pacific.comp55.starter;
import acm.graphics.GImage;
import acm.graphics.GPoint;
import java.lang.Math;

public class ShipSprite extends GImage {

	private MainClass program;
    private double movementSpeed;
    private GPoint currentLocation;
	private GPoint targetLocation;

	private boolean initialUpdate = true;

    public ShipSprite(MainClass program, String image, double movementSpeed) {
        super(image);
		this.program = program;
        this.movementSpeed = movementSpeed;
    }

	/**
	 * Runs once the first time updateLocation is called.
	 */
	private void firstUpdate() {
		// Set the ship's target location to it's initial position
		GPoint target = offsetLocation(this.getLocation());
		setTargetLocation(target);
	}

	private GPoint offsetLocation(GPoint location) {
		double offsetX = this.getWidth() / 2;
		double offsetY = this.getHeight() / 2;
		double oldX = location.getX();
		double oldY = location.getY();
		return new GPoint(oldX + offsetX, oldY + offsetY);
	}

    public void updateLocation() {

		// Used to initialize the starting target location as the sprite's
		// current location
		if (initialUpdate) {
			firstUpdate();
			initialUpdate = false;
		}

		double imageWidth = this.getHeight();
		double imageHeight = this.getWidth();
        currentLocation = this.getLocation();

		// Use trigonometry to move ship in a straight line at
		// a constant speed towards the target location

		// Offset the position so that the coordinates are centered to the image
		double currentX = currentLocation.getX() + imageWidth / 2;
		double currentY = currentLocation.getY() + imageHeight / 2;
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

		// Remove the offset
		this.setLocation(currentX + moveX - imageWidth / 2, currentY + moveY - imageHeight / 2);
    }

	public void setTargetLocation(GPoint location) {
		this.targetLocation = location;
	}
}
