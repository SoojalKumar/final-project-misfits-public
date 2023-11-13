package edu.pacific.comp55;
import acm.graphics.GImage;
import acm.graphics.GOval;
import acm.graphics.GPoint;

public class ShipGrid {
    // Constants
	private static final String GRID_IMAGE = "images/Player/ship_layout.png";
	private static final GPoint PLAYER_START = new GPoint(4, 6);
	private static final int GRID_SIZE = 64;

    private Main program;
    private GImage img;
    private PlayerSprite player;

    public ShipGrid(Main program, PlayerSprite player) {
        this.program = program;
        this.player = player;
        this.img = new GImage(GRID_IMAGE);
    }

    public void draw() {
        program.add(img);
        centerImage();
    }

    /**
     * Sets the player image to the PLAYER_START coordinate position.
     */
    public void setPlayerPosition() {
        // Get the intended coordinate location
        double x = PLAYER_START.getX();
        double y = PLAYER_START.getY();

        // Calculate pixel offset based on current location of image
        // The grid image will likely not be at (0, 0) pixels of the window
        centerImage();
        double offsetX = GRID_SIZE - img.getX();
        double offsetY = GRID_SIZE - img.getY();

        // Convert the coordinate location into pixels and apply pixel offset
        GPoint pixelCoords = new GPoint(x * GRID_SIZE - offsetX, y * GRID_SIZE - offsetY);

        // Move pixels to be centered on the grid square
        pixelCoords = squareOffset(pixelCoords);

        player.setLocation(pixelCoords);
        player.offsetLocation();
    }

    /**
     * Given a pixel position of the top left of a square within the grid,
     * offsets the point such that its pixel location at the center of the
     * square of the grid
     * 
     * @param pixelPoint
     * @return GPoint
     */
    private GPoint squareOffset(GPoint pixelPoint) {
        pixelPoint.translate(GRID_SIZE / 2, GRID_SIZE / 2);
        return pixelPoint;
    }

    /**
     * Centers the grid image based on the image's size and the size of the Main
     * graphics window
     */
    private void centerImage() {
        double leftWidthX = Main.PROGRAM_WIDTH / 2;
        double leftHeightY = Main.PROGRAM_HEIGHT;

        double x = (leftWidthX - img.getWidth())/2;
        double y = (leftHeightY - img.getHeight())/2;

        img.setLocation(x, y);
    }

}
