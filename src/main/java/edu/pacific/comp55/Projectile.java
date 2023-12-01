package edu.pacific.comp55;

import acm.graphics.GPoint;
import acm.graphics.GRectangle;

/**
 * General class for a projectile that moves in a straight line towards a point
 * 
 * Copies much of the code from ShipSprite
 */
public class Projectile {
    private MenuClass menu;
    private double movementSpeed;
    private CenteredImageClass image;
    private GPoint targetLocation;
    private double velX = 0.0d;
    private double velY = 0.0d;

    public Projectile(MenuClass menu) {
        this.menu = menu;
    }

    public void update() {
        image.move(velX, velY);
    }

    public void goTowards(GPoint location) {
        GPoint currentLocation = image.getLocation();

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

    public GRectangle getBounds() {
        return image.getBounds();
    }
}
