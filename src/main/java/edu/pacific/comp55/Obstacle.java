package edu.pacific.comp55;

import java.util.Random;

import acm.graphics.GImage;

public class Obstacle extends GImage {
    private static final String[] OBSTACLE_IMAGES = {
        "images/obstacles/spr_big_meteor.png",
        "images/obstacles/spr_meteor_small.png"
    };

    private MenuClass menu;
    private ShipSprite ship;
    private double speed;
    private boolean isActive;

    public Obstacle(MenuClass menu, ShipSprite ship, double speed) {
        super(getRandomObstacleImage(), Main.PROGRAM_WIDTH / 2 + generateRandomX(Main.PROGRAM_WIDTH / 2), -50);
        this.menu = menu;
        this.ship = ship;
        this.speed = speed;
        this.isActive = true;

        // Scale down the obstacle size, e.g., to half its original size
        this.scale(0.5);

        menu.add(this);
    }

    private static String getRandomObstacleImage() {
        Random rand = new Random();
        return OBSTACLE_IMAGES[rand.nextInt(OBSTACLE_IMAGES.length)];
    }

    private static double generateRandomX(int maxWidth) {
        Random rand = new Random();
        return rand.nextDouble() * maxWidth;
    }

    public void update() {
        if (!isActive)
            return;

        this.move(0, speed); // Move downward
        if (this.getY() > Main.PROGRAM_HEIGHT) {
            menu.remove(this);
            isActive = false;
        }

        if (isCollidingShip()) {
            handleCollision();
        }
    }

    private void handleCollision() {
        System.out.println("Collision with ship detected!");
        isActive = false;
        menu.remove(this);
        menu.getMainProgram().decreaseHealth(); // This method will be added in Main class
    }


    public boolean isCollidingShip() {
        if (this.getBounds().intersects(ship.getBounds())) {
            return true;
        }
        return false;
    }
}
