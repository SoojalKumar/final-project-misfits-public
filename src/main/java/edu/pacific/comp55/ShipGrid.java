package edu.pacific.comp55;

import java.util.ArrayList;
import java.util.HashMap;

import acm.graphics.GImage;
import acm.graphics.GPoint;

public class ShipGrid {
    // Constants
    public static final String GRID_IMAGE = "images/Player/ship_layout.png";
    public static final GPoint PLAYER_START = new GPoint(4, 6);
    public static final int SQUARE_SIZE = 64;
    public static final int X_SQUARES = 7;
    public static final int Y_SQUARES = 10;

    // Define playable space with walls
    // Defining constants with help from StackOverflow
    // https://stackoverflow.com/a/12670428
    public static final ArrayList<GPoint> VERTICAL_WALLS = new ArrayList<GPoint>() {
        // Coordinates start at (1, 1). The top-left most square is at (1, 1)
        // Squares within this list behave as if the left vertical side of the
        // square is a wall
        {
            // Helm
            add(new GPoint(4, 2));
            add(new GPoint(4, 3));
            add(new GPoint(5, 2));
            add(new GPoint(5, 3));

            // Left side
            add(new GPoint(3, 4));
            add(new GPoint(3, 5));
            add(new GPoint(3, 6));
            add(new GPoint(3, 7));

            // Right side
            add(new GPoint(6, 4));
            add(new GPoint(6, 5));
            add(new GPoint(6, 6));
            add(new GPoint(6, 7));

            // Internal walls
            add(new GPoint(4, 5));
            add(new GPoint(5, 5));
            add(new GPoint(5, 4));
            add(new GPoint(3, 7));
            add(new GPoint(6, 7));

            // Left Engine
            add(new GPoint(4, 7));
            add(new GPoint(4, 8));
            add(new GPoint(2, 7));
            add(new GPoint(2, 8));
            add(new GPoint(2, 9));
            add(new GPoint(3, 9));

            // Right Engine
            add(new GPoint(5, 7));
            add(new GPoint(5, 8));
            add(new GPoint(7, 7));
            add(new GPoint(7, 8));
            add(new GPoint(7, 9));
            add(new GPoint(6, 9));

        }
    };
    public static final ArrayList<GPoint> HORIZONTAL_WALLS = new ArrayList<GPoint>() {
        // Coordinates start at (1, 1). The top-left most square is at (1, 1)
        // Squares within this list behave as if the top horizontal side of the
        // square is a wall
        {
            add(new GPoint(4, 2));

            add(new GPoint(3, 4));
            add(new GPoint(5, 4));

            add(new GPoint(4, 5));

            add(new GPoint(2, 7));
            add(new GPoint(4, 7));
            add(new GPoint(6, 7));

            add(new GPoint(3, 9));
            add(new GPoint(5, 9));

            add(new GPoint(2, 10));
            add(new GPoint(6, 10));
        }
    };

    // Static HashMap initialization found online
    // https://www.baeldung.com/java-initialize-hashmap
    public static final HashMap<GridCoord, ShipSystems> SYSTEM_LOCATIONS;
    static {
        SYSTEM_LOCATIONS = new HashMap<GridCoord, ShipSystems>();
        SYSTEM_LOCATIONS.put(new GridCoord(4, 5), ShipSystems.REACTOR);
        SYSTEM_LOCATIONS.put(new GridCoord(4, 2), ShipSystems.HELM);
        SYSTEM_LOCATIONS.put(new GridCoord(5, 4), ShipSystems.OXYGEN);
        SYSTEM_LOCATIONS.put(new GridCoord(6, 9), ShipSystems.MINIGUN);
        SYSTEM_LOCATIONS.put(new GridCoord(2, 9), ShipSystems.ENGINE);
        SYSTEM_LOCATIONS.put(new GridCoord(6, 7), ShipSystems.RADAR);
        SYSTEM_LOCATIONS.put(new GridCoord(2, 7), ShipSystems.AIRLOCK);
    }

    private CenteredImageClass img;

    public ShipGrid() {
        this.img = new CenteredImageClass(GRID_IMAGE);
    }

    public CenteredImageClass getImage() {
        return this.img;
    }

    public void setLocation(double x, double y) {
        this.img.setLocation(x, y);
    }

    // /**
    //  * Sets the player image to the PLAYER_START coordinate position.
    //  */
    // public void setPlayerPosition() {
    //     // Get the intended coordinate location
    //     double x = PLAYER_START.getX();
    //     double y = PLAYER_START.getY();

    //     // Calculate pixel offset based on current location of image
    //     // The grid image will likely not be at (0, 0) pixels of the window
    //     // centerImage();
    //     double offsetX = SQUARE_SIZE - img.getX();
    //     double offsetY = SQUARE_SIZE - img.getY();

    //     // Convert the coordinate location into pixels and apply pixel offset
    //     GPoint pixelCoords = new GPoint(x * SQUARE_SIZE - offsetX, y * SQUARE_SIZE - offsetY);

    //     // Move pixels to be centered on the grid square
    //     pixelCoords = squareOffset(pixelCoords);

    //     player.setLocation(pixelCoords);
    // }

    // public void setPlayer(PlayerSprite player) {
    //     this.player = player;
    //     setPlayerPosition();
    // }

    // /**
    //  * Returns the grid location of the player
    //  * 
    //  * @return GridCoords
    //  */
    // public GridCoord getPlayerGridLocation() {
    //     GPoint playerPixelLocation = player.getLocation();
    //     return convertPixelToGrid(playerPixelLocation);
    // }

    /**
     * Given a GPoint representing a pixel location, returns a GPoint describing
     * the location within the ship grid
     * 
     * One-indexed
     * (1, 1) is the top left most space within the grid
     * 
     * @param pixelLocation
     * @return
     */
    public GridCoord convertPixelToGrid(GPoint pixelLocation) {
        double x = pixelLocation.getX();
        double y = pixelLocation.getY();

        GridCoord gridLocation = new GridCoord(
                Math.floor(x / ShipGrid.SQUARE_SIZE),
                Math.floor(y / ShipGrid.SQUARE_SIZE));
        return gridLocation;
    }

    public GPoint convertGridToPixel(double gridX, double gridY) {
        double pixelX = gridX * SQUARE_SIZE;
        double pixelY = gridY * SQUARE_SIZE;

        double offsetXPixels = img.getX();
        double offsetYPixels = img.getY();

        return new GPoint(pixelX + offsetXPixels, pixelY + offsetYPixels);
    }

    public GPoint convertGridToPixel(GridCoord coord) {
        double x = coord.getX();
        double y = coord.getY();

        return convertGridToPixel(x, y);
    }

    /**
     * Given a GridCoordinate representing an object's grid location and an intended
     * movement direction, returns a boolean representing if a movement could
     * occur without bumping into a wall of the ship grid
     * 
     * @param gridLocation
     * @param dir
     * @return
     */
    public boolean canObjectMove(GridCoord gridLocation, Direction dir) {
        switch (dir) {
            case DOWN:
                return !getDownWall(gridLocation);
            case LEFT:
                return !getLeftWall(gridLocation);
            case RIGHT:
                return !getRightWall(gridLocation);
            case UP:
                return !getUpWall(gridLocation);
            default:
                return false;
        }
    }

    /**
     * Given a GPoint representing an object's pixel location and an intended
     * movement direction, returns a boolean representing if a movement could
     * occur without bumping into a wall of the ship grid
     * 
     * @param pixelLocation
     * @param dir
     * @return if can move
     */
    public boolean canObjectMove(GPoint pixelLocation, Direction dir) {
        GridCoord gridLocation = convertPixelToGrid(pixelLocation);
        return canObjectMove(gridLocation, dir);
    }

    /**
     * Given a location in the form of a GPoint and a boolean that represents if
     * an object wants to move left or not move left (right), returns a boolean
     * that is true if the object can move in the specified direction (no wall)
     * and false if the object can not move in that direction (wall)
     * 
     * @param location
     * @param leftMovement
     * @return If movement is possible
     */
    public boolean checkVertical(GPoint location, boolean leftMovement) {
        if (leftMovement) {
            if (VERTICAL_WALLS.contains(location)) {
                return false;
            } else {
                return true;
            }
        } else {
            if (VERTICAL_WALLS.contains(new GPoint(location.getX() + 1, location.getY()))) {
                return false;
            } else {
                return true;
            }
        }
    }

    public boolean getLeftWall(GPoint location) {
        return VERTICAL_WALLS.contains(location);
    }

    public boolean getRightWall(GPoint location) {
        return VERTICAL_WALLS.contains(new GPoint(location.getX() + 1, location.getY()));
    }

    public boolean getUpWall(GPoint location) {
        return HORIZONTAL_WALLS.contains(location);
    }

    public boolean getDownWall(GPoint location) {
        return HORIZONTAL_WALLS.contains(new GPoint(location.getX(), location.getY() + 1));
    }

    public double getX() {
        return img.getX();
    }

    public double getY() {
        return img.getY();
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
        pixelPoint.translate(SQUARE_SIZE / 2, SQUARE_SIZE / 2);
        return pixelPoint;
    }

    /**
     * Centers the grid image based on the image's size and the size of the Main
     * graphics window
     */
    private void centerImage() {
        double leftWidthX = Main.PROGRAM_WIDTH / 2;
        double leftHeightY = Main.PROGRAM_HEIGHT;

        double x = (leftWidthX - img.getWidth()) / 2;
        double y = (leftHeightY - img.getHeight()) / 2;

        img.setLocation(x, y);
    }

    public ShipSystems getSystemAt(GridCoord coord) {
        return SYSTEM_LOCATIONS.get(coord);
    }

    // public ShipSystems getSystemAtPlayer() {
    //     System.out.println(getSystemAt(getPlayerGridLocation()));
    //     return getSystemAt(getPlayerGridLocation());
    // }

    // Testing function
    public static void main(String[] args) {
        Main program = new Main();
        program.start();
        program.menuManager.loadGame();
    }
}
