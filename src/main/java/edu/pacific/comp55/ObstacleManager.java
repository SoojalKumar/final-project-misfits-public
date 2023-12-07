package edu.pacific.comp55;

import java.util.ArrayList;
import java.util.Random;

import acm.graphics.GCompound;
import acm.graphics.GImage;

public class ObstacleManager {
    public static int asteroidSpawnRate = 20;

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
            obstacle.move(0, 2);
        }

        counter++;
    }

    public void addAsteroid(int count) {
        for (int i = 0; i < count; i++) {

            GImage asteroid = new GImage(Obstacle.OBSTACLE_IMAGES[0]);
            double x = rand.nextDouble(540, 1080);
            double y = -50;

            asteroid.setLocation(x, y);
            obstacleCompound.add(asteroid);
            obstacleArray.add(asteroid);
        }
    }

    public GCompound getObstacleCompound() {
        return obstacleCompound;
    }
}
