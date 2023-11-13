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
	private ShipGrid grid;

    public PlayerSprite(Main program, ShipGrid grid) {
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
    }

	private GPoint getGridLocation() {
		this.grid = program.grid;
		double x = this.getX();
		double y = this.getY();

		GPoint gridLocation = new GPoint(Math.floor((x + grid.getX() + this.getWidth()/2) / ShipGrid.GRID_SIZE), Math.floor((y + grid.getY() + this.getHeight()/2) / ShipGrid.GRID_SIZE));
		return gridLocation;
	}

	public void moveLeft() {
		GPoint gridLocation = getGridLocation();
		if (grid.checkVertical(gridLocation, true)) {
			this.move(-ShipGrid.GRID_SIZE, 0);
		}
		System.out.println(this.getGridLocation());
	}
	public void moveRight() {
		GPoint gridLocation = getGridLocation();
		if (grid.checkVertical(this.getLocation(), false)) {
			this.move(ShipGrid.GRID_SIZE, 0);
		}
		System.out.println(this.getGridLocation());
	}
	public void moveUp() {
		GPoint gridLocation = getGridLocation();
		this.move(0, -ShipGrid.GRID_SIZE);
		System.out.println(this.getGridLocation());
	}
	public void moveDown() {
		GPoint gridLocation = getGridLocation();
		this.move(0, ShipGrid.GRID_SIZE);
		System.out.println(this.getGridLocation());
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
}
