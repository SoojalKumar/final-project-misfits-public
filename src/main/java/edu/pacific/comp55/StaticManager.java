package edu.pacific.comp55;

import acm.graphics.GRectangle;

public class StaticManager {
    
    private StaticImage staticImage;

    public StaticManager(MenuClass menu) {
        this.staticImage = new StaticImage("images/transparent540x720.png");
        staticImage.setLocation(Main.CENTER_X, 0);
        menu.push(staticImage);
    }

    public void update() {
        staticImage.createRandomPixel(100);
        // staticImage.resetRegion(100, 100, 50, 50);
    }

    public void resetRect(GRectangle area) {
        int x = (int) area.getX() - (int) staticImage.getX();
        int y = (int) area.getY();
        int width = (int) area.getWidth();
        int height = (int) area.getHeight();
        staticImage.resetRegion(x, y, width, height);
    }
}
