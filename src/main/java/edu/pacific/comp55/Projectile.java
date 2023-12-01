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
    private double velX = 0.0d;
    private double velY = 0.0d;

    public Projectile(MenuClass menu) {
        this.menu = menu;
    }

    public Projectile(MenuClass menu, String file) {
        this.menu = menu;
        setImage(file);
    }

    public void setImage(String file) {
        this.image = new CenteredImageClass(file);
    }

    public void update() {
        image.move(velX, velY);
    }

    public void setSpeed(double speed) {
        this.movementSpeed = speed;
    }

    public void setLocation(GPoint location) {
        image.setLocation(location);
    }

    public void setLocation(double x, double y) {
        image.setLocation(x, y);
    }

    public void setDirectionTowards(GPoint targetLocation) {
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

    public void addToMenu() {
        menu.add(image);
    }
}
