package edu.pacific.comp55;

import acm.graphics.GDimension;
import acm.graphics.GPoint;
import acm.graphics.GRectangle;

/**
 * General class for a projectile that moves in a straight line towards a point
 * 
 * Copies much of the code from ShipSprite
 */
public class Projectile extends CenteredImageClass {
    private double movementSpeed;
    public double velX = 0.0d;
    public double velY = 0.0d;

    // Variables to save the initial dimensions of the image to be reset later
    private GDimension originalSize;

    public Projectile(String file) {
        super(file);
        this.originalSize = this.getSize();
    }

    public void update() {
        this.move(velX, velY);
    }

    public void setSpeed(double speed) {
        this.movementSpeed = speed;
    }

    public double getSpeed() {
        return this.movementSpeed;
    }

    public void resetSize() {
        this.setSize(originalSize);
    }

    public void setDirectionTowards(Direction dir) {
        switch (dir) {
            case DOWN:
                velY = movementSpeed;
                break;
            case LEFT:
                velX = -movementSpeed;
                break;
            case RIGHT:
                velX = movementSpeed;
                break;
            case UP:
                velY = -movementSpeed;
                break;
            default:
                break;
        }
    }

    public void setDirectionTowards(GPoint targetLocation) {
        GPoint currentLocation = this.getLocation();

        System.err.println(targetLocation);
        System.err.println(currentLocation);

		double currentX = currentLocation.getX();
		double currentY = currentLocation.getY();
		double targetX = targetLocation.getX();
		double targetY = targetLocation.getY();
		double diffX = targetX - currentX;
		double diffY = targetY - currentY;

        double angle = Math.atan2(diffY, diffX);
		velX = Math.cos(angle) * this.movementSpeed;
		velY = Math.sin(angle) * this.movementSpeed;
    }

    public boolean isOverlappingWindow() {
        GRectangle thisBounds = this.getBounds();

        return thisBounds.intersects(Main.WINDOW_BOUNDS);
    }
}
