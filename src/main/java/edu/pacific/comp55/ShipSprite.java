package edu.pacific.comp55;
import acm.graphics.GImage;
import acm.graphics.GPoint;
import acm.graphics.GRectangle;

import java.lang.Math;

public class ShipSprite extends CenteredImageClass {

    public static final double SHIP_SPEED_FACTOR = 0.33d;

	private static final String IMAGE_STRING = "images/SpaceShip/Main Ship - Base - Full health.png";
	private double speed = 0.0d;
	private GPoint targetLocation;

	private boolean initialUpdate = true;

    public ShipSprite() {
        super(IMAGE_STRING);
    }

	public void setImage(String file) {
		super.setCenteredImage(new GImage(file));
	}

	public void update() {
        // Update speed based on power
        setSpeed(ReactorMinigame.enginePower * SHIP_SPEED_FACTOR);


        // Collision checking
        GRectangle intendedBounds = getIntendedBounds();

        GRectangle barrier = new GRectangle();
        barrier.setSize(1, Main.PROGRAM_HEIGHT);
        barrier.setLocation(Main.CENTER_X, 0);

        // Stop ship movement if about to cross center
        if (intendedBounds.intersects(barrier)) {
            return;
        }

        updateLocation();
	}

	public GPoint getIntendedNextLocation() {
        GPoint currentLocation = this.getLocation();

		// Used to initialize the starting target location as the sprite's
		// current location
		if (initialUpdate) {
			GPoint target = this.getLocation();
			setTargetLocation(target);
			initialUpdate = false;
			return currentLocation;
		}


		// Use trigonometry to move ship in a straight line at
		// a constant speed towards the target location

		double currentX = currentLocation.getX();
		double currentY = currentLocation.getY();
		double targetX = targetLocation.getX();
		double targetY = targetLocation.getY();
		double diffX = targetX - currentX;
		double diffY = targetY - currentY;

		// Do not change position if close enough to the target point
		if (Math.sqrt(diffX * diffX + diffY * diffY) < (speed + 1)) {
			return currentLocation;
		}

        double angle = Math.atan2(diffY, diffX);
		double moveX = Math.cos(angle) * this.speed;
		double moveY = Math.sin(angle) * this.speed;

		return new GPoint(currentX + moveX, currentY + moveY);
	}

	public GRectangle getIntendedBounds() {
		double width = this.getWidth();
		double height = this.getHeight();
		GPoint next = this.getIntendedNextLocation();
		double nextX = next.getX();
		double nextY = next.getY();

		GRectangle bounds = new GRectangle(width, height);

		// Center bounds
		bounds.setLocation(nextX - width/2, nextY - height/2);

		return bounds;
	}

	public void setSpeed(double speed) {
		this.speed = speed;
	}

    public void updateLocation() {
		this.setLocation(getIntendedNextLocation());
    }

	public void setTargetLocation(GPoint location) {
		this.targetLocation = location;
	}
}
