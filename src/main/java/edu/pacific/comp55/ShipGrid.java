package edu.pacific.comp55;
import acm.graphics.GImage;

public class ShipGrid {
    // Constants
	private static final String GRID_IMAGE = "images/Player/ship_layout.png";
	private static final int GRID_SIZE = 64;

    private Main program;
    private GImage img;

    public ShipGrid(Main program) {
        this.program = program;
        this.img = new GImage(GRID_IMAGE);
    }

    public void draw() {
        program.add(img);
        centerImage();
    }

    /**
     * Centers the grid image based on the image's size and the size of the Main
     * graphics window
     */
    private void centerImage() {
        float x = Main.CENTER_X / 2;
        float y = Main.CENTER_Y;

        x -= img.getWidth() / 2;
        y -= img.getHeight() / 2;

        this.img.setLocation(x, y);
    }
}
