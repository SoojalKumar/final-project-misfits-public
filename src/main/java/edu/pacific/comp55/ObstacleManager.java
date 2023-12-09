package edu.pacific.comp55;

import java.util.ArrayList;
import java.util.Random;

import acm.graphics.GCompound;
import acm.graphics.GImage;
import acm.graphics.GRectangle;

public class ObstacleManager {
    public static int asteroidSpawnRate = 500;
    public static final double ASTEROID_SPEED = 0.2d;

    private Random rand = new Random();

    private GCompound obstacleCompound = new GCompound();
    private ArrayList<GImage> obstacleArray = new ArrayList<GImage>();

    private long counter = 0;

    public ObstacleManager() {

    }

    public void update() {
        if (counter % asteroidSpawnRate == 0) {
            this.addAsteroid(1);
        }

        for (GImage obstacle : obstacleArray) {
            obstacle.move(0, ASTEROID_SPEED);
        }

        counter++;
        checkCollision();
    }

    private void checkCollision() {
        GRectangle shipBounds = GameplayMenu.ship.getBounds();

        ArrayList<GImage> toBeRemoved = new ArrayList<GImage>();

        for (GImage obstacle : obstacleArray) {
            GRectangle obstacleBounds = obstacle.getBounds();

            if (shipBounds.intersects(obstacleBounds)) {
                toBeRemoved.add(obstacle);
            }
        }

        for (GImage obstacle : toBeRemoved) {
            removeAsteroid(obstacle);
        }
    }

    public void removeAsteroid(GImage asteroid) {
        obstacleCompound.remove(asteroid);
        obstacleArray.remove(asteroid);
    }

    public void addAsteroid(int count) {
        for (int i = 0; i < count; i++) {

            GImage asteroid = new GImage(Obstacle.OBSTACLE_IMAGES[0]);
            double x = rand.nextDouble(540, 1080);
            double y = -150;

            asteroid.setLocation(x, y);
            obstacleCompound.add(asteroid);
            obstacleArray.add(asteroid);
        }
    }

    public GCompound getObstacleCompound() {
        return obstacleCompound;
    }
}
