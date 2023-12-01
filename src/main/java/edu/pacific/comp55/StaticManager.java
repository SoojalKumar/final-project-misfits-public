package edu.pacific.comp55;

import acm.graphics.GRectangle;

public class StaticManager {
    
    private StaticImage staticImage;

    public StaticManager(MenuClass menu) {
        this.staticImage = new StaticImage("images/transparent540x720.png");
        staticImage.setLocation(Main.CENTER_X, 0);
        menu.push(staticImage);
        staticImage.createRandomPixel(1000000);
    }

    public void update() {
        staticImage.createRandomPixel(1000);
        // staticImage.resetRegion(100, 100, 50, 50);
    }

    public void resetRect(GRectangle resetZone) {
        // Cull area that exceeds the bounds of the staticImage
        GRectangle staticArea = staticImage.getBounds();
        resetZone = resetZone.intersection(staticArea);

        // Do some math to offset x values since the image's (0, 0) is at the
        // middle of the screen
        int x = (int) resetZone.getX() - (int) staticImage.getX();

        int y = (int) resetZone.getY();
        int width = (int) resetZone.getWidth();
        int height = (int) resetZone.getHeight();

        staticImage.resetRegion(x, y, width, height);
    }

    public void sendToBack() {
        this.staticImage.sendToBack();
    }

    public void sendToFront() {
        this.staticImage.sendToFront();
    }
}
