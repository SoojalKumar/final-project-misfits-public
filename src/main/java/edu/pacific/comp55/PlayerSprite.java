package edu.pacific.comp55;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import acm.graphics.GImage;
import acm.graphics.GObject;
import acm.graphics.GPoint;

public class PlayerSprite extends GImage {
	
	// SpriteSheet Constants
	private static final String PLAYER_IMAGE = "images\\Player\\space man.png";
	private static final int GRID_WIDTH = 340;
	private static final int GRID_HEIGHT = 500;

	private Main program;
    private double movementSpeed;
    private GPoint currentLocation;
	private double width;
	private double height;

    private boolean movingUp;
	private boolean movingLeft;
	private boolean movingDown;
	private boolean movingRight;

	private BufferedImage spriteSheet;

    public PlayerSprite(Main program, String image, double movementSpeed) {
        super(image);
		this.program = program;
        this.movementSpeed = movementSpeed;
		this.width = this.getWidth();
		this.height = this.getHeight();
    }

	private void newImage() {
		// Image cropping done with help from GeeksForGeeks:
		// https://www.geeksforgeeks.org/java-program-to-crop-image-using-bufferedimage-class/#

		try {
			spriteSheet = ImageIO.read(new File(PLAYER_IMAGE));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		BufferedImage sprite = spriteSheet.getSubimage(0, 0, GRID_WIDTH, GRID_HEIGHT);
		this.setImage(sprite);
	}

    public void updateLocation(boolean movingUp, boolean movingLeft, boolean movingDown, boolean movingRight) {
		newImage();

        currentLocation = this.getLocation();
        this.movingUp = movingUp;
        this.movingLeft = movingLeft;
        this.movingDown = movingDown;
        this.movingRight = movingRight;

		GPoint nextLoc = intendedNextLocation();
		double nextX = nextLoc.getX();
		double nextY = nextLoc.getY();

		GObject topLeft = program.getElementAt(nextX, nextY);
		GObject bottomLeft = program.getElementAt(nextX, nextY + height);
		GObject topRight = program.getElementAt(nextX + width, nextY);
		GObject bottomRight = program.getElementAt(nextX + width, nextY + height);
		
		if (!(topLeft == null || topLeft == this)) {
			return;
		}
		if (!(bottomLeft == null || bottomLeft == this)) {
			return;
		}
		if (!(topRight == null || topRight == this)) {
			return;
		}
		if (!(bottomRight == null || bottomRight == this)) {
			return;
		}
		
		this.setLocation(intendedNextLocation());
    }

    private GPoint intendedNextLocation() {
        double x = currentLocation.getX();
        double y = currentLocation.getY();

		// Null movement check using XOR operator
		if (movingUp ^ movingDown) {
			if (movingUp) {
                y -= movementSpeed;
			} else {
                y += movementSpeed;
			}
		}
		if (movingLeft ^ movingRight) {
			if (movingLeft) {
                x -= movementSpeed;
			} else {
                x += movementSpeed;
			}
		}

        return new GPoint(x, y);
    }

    
}
