package edu.pacific.comp55;

import acm.graphics.GImage;
import java.util.Random;

public class Obstacle extends GImage {
    private static final String[] OBSTACLE_IMAGES = {
        "images/obstacles/spr_big_meteor.png", 
        "images/obstacles/spr_meteor_small.png"
    };

    private Main program;
    private ShipSprite ship;
    private double speed;
    private boolean isActive;

    public Obstacle(Main program, ShipSprite ship, double speed) {
        super(getRandomObstacleImage(), program.PROGRAM_WIDTH, generateRandomY(program.PROGRAM_HEIGHT));
        this.program = program;
        this.ship = ship;
        this.speed = speed;
        this.isActive = true;

        program.add(this);
    }

    private static String getRandomObstacleImage() {
        Random rand = new Random();
        return OBSTACLE_IMAGES[rand.nextInt(OBSTACLE_IMAGES.length)];
    }

    private static double generateRandomY(int maxHeight) {
        Random rand = new Random();
        return rand.nextDouble() * (maxHeight - 50); // Assuming 50 is the height of the obstacle
    }

    public void update() {
        if (!isActive) return;

        this.move(-speed, 0);
        if (this.getX() + this.getWidth() < 0) {
            program.remove(this);
            isActive = false;
        }

        if (this.getBounds().intersects(ship.getBounds())) {
            handleCollision();
        }
    }

    private void handleCollision() {
        System.out.println("Collision with ship detected!");
        isActive = false;
        program.remove(this);
    }
}
