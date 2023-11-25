package edu.pacific.comp55;

import java.awt.Color;

import acm.graphics.GImage;
import acm.graphics.GRect;

/**
 * Class for minigames
 * Adds a darkened backdrop image
 * If loaded, core gameplay loop will still continue in background
 */
public abstract class MinigameClass extends MenuClass {

    private static final String IMAGE_STRING = "images/transparent.png";

    private GImage overlay;
    private double width;
    private double height;
    public GRect container;

    public MinigameClass(Main program, double width, double height) {
        super(program);
        this.width = width;
        this.height = height;

        overlay = new GImage(IMAGE_STRING);
        push(overlay);
        pushCenteredRect(width, height);
    }

    /**
     * Function for creating a simple centered rectangle to contain the intractable elements
     */

    public void pushCenteredRect(double width, double height) {
        double offsetX = width / 2;
        double offsetY = height / 2;
        double x = Main.CENTER_X - offsetX;
        double y = Main.CENTER_Y - offsetY;

        container = new GRect(width, height); 
        container.setLocation(x, y);
        container.setFillColor(Color.WHITE);
        container.setFilled(true);

        push(container);
    }
}
