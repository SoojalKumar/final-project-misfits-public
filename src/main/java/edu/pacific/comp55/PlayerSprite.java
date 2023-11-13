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
	private static final String PLAYER_IMAGE = "images/Player/space man.png";
	private static final int SPRITE_WIDTH = 340;
	private static final int SPRITE_HEIGHT = 500;
	private static final int GRID_SIZE = 64;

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
	private int animation = 0;

    public PlayerSprite(Main program) {
        super(PLAYER_IMAGE);
		this.program = program;
        this.movementSpeed = GRID_SIZE;
		this.width = this.getWidth();
		this.height = this.getHeight();

		try {
			spriteSheet = ImageIO.read(new File(PLAYER_IMAGE));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		this.scale(0.2); // Scale player sprite to ~64 pixels
		this.animate(); // Call animate to crop sprite sheet
    }

	public void animate() {
		// Image cropping done with help from GeeksForGeeks:
		// https://www.geeksforgeeks.org/java-program-to-crop-image-using-bufferedimage-class/#
		if (animation >= 5) {
			animation = 0;
		}

		int x = SPRITE_WIDTH * animation;
		int y = 0;
		int width = SPRITE_WIDTH;
		int height = SPRITE_HEIGHT;
		BufferedImage sprite = spriteSheet.getSubimage(x, y, width, height);
		this.setImage(sprite);

		
		animation++;
	}

	private BufferedImage flipImage(BufferedImage image) {
		// TODO
		// https://stackoverflow.com/questions/23457754/how-to-flip-bufferedimage-in-java

		return image;
	}

    public void updateLocation(boolean movingUp, boolean movingLeft, boolean movingDown, boolean movingRight) {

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
		
		// Collision Detection
		// if (!(topLeft == null || topLeft == this)) {
		// 	return;
		// }
		// if (!(bottomLeft == null || bottomLeft == this)) {
		// 	return;
		// }
		// if (!(topRight == null || topRight == this)) {
		// 	return;
		// }
		// if (!(bottomRight == null || bottomRight == this)) {
		// 	return;
		// }
		
		this.setLocation(intendedNextLocation());
    }

	/**
	 * Moves the image to place the center of the image at its location (at the
	 * top-left anchor)
	 */
	public void offsetLocation() {
		double x = this.getWidth();
		double y = this.getHeight();
		this.move(-x/2, -y/2);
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
