package edu.pacific.comp55.starter;
import acm.graphics.GImage;
import acm.graphics.GLine;
import acm.graphics.GPoint;
import java.lang.Math;

public class shipSprite extends GImage {

	private mainClass program;
    private double movementSpeed;
    private GPoint currentLocation;
	private GPoint targetLocation;

    public shipSprite(mainClass program, String image, double movementSpeed) {
        super(image);
		this.program = program;
        this.movementSpeed = movementSpeed;

		// Set the ship's target location to it's initial position
		setTargetLocation(this.getLocation());
    }

    public void updateLocation() {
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
