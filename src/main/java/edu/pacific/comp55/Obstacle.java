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
        super(getRandomObstacleImage(), program.PROGRAM_WIDTH / 2 + generateRandomX(program.PROGRAM_WIDTH / 2), -50);
        // The -50 Y position starts the obstacle just above the top edge of the screen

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

    private static double generateRandomX(int maxWidth) {
        Random rand = new Random();
        return rand.nextDouble() * maxWidth;
    }

    public void update() {
        if (!isActive) return;

        this.move(0, speed); // Move downward
        if (this.getY() > program.PROGRAM_HEIGHT) {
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
        // Additional collision handling logic
    }
}