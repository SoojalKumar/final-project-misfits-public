package edu.pacific.comp55;

import java.awt.Color;

import acm.graphics.GImage;
import acm.graphics.GObject;
import acm.graphics.GPoint;
import acm.graphics.GRect;

/**
 * Class for minigames
 * Adds a darkened backdrop image
 * If loaded, core gameplay loop will still continue in background
 */
public abstract class MinigameClass extends MenuClass {

    private static final String IMAGE_STRING = "images/transparent.png";

    private GImage overlay;
    public GRect container;

    public MinigameClass(Main program, double width, double height) {
        super(program);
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
    
    public GObject getElementAt(GPoint pos) {
    	return this.getElementAt(pos);
    }
    
    public GObject getElementAt(int x, int y) {
    	GPoint pos = new GPoint(x, y);
    	return this.getElementAt(pos);
    }

    @Override
    public void interact() {
        program.menuManager.unloadMinigame();
    }
}
