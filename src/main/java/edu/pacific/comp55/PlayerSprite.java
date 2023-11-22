package edu.pacific.comp55;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import acm.graphics.GImage;
import acm.graphics.GPoint;

@SuppressWarnings("unused")
public class PlayerSprite extends GImage {
	
	// SpriteSheet Constants
	private static final String SPRITE_SHEET = "images/Player/space man.png";
	private static final int SPRITE_WIDTH = 340;
	private static final int SPRITE_HEIGHT = 500;

	private Main program;
	private BufferedImage spriteSheet;
	private int animation = 0;
	private float movementAmount; // Movement amount in pixels
	private GPoint gridLocation;
	private ShipGrid grid;

    public PlayerSprite(Main program, ShipGrid grid) {
        super(SPRITE_SHEET);
		this.program = program;
        this.movementAmount = ShipGrid.GRID_SIZE;
		this.grid = grid;

		try {
			this.spriteSheet = ImageIO.read(new File(SPRITE_SHEET));
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("Failed to read spriteSheet!");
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

	public GPoint getGridLocation() {
		double x = this.getX();
		double y = this.getY();

		GPoint gridLocation = new GPoint(
			Math.floor((x + grid.getX() + this.getWidth()/2) / ShipGrid.GRID_SIZE), 
			Math.floor((y + grid.getY() + this.getHeight()/2) / ShipGrid.GRID_SIZE)
		);
		return gridLocation;
	}

	public void setGrid(ShipGrid grid) {
		this.grid = grid;
	}

	// Movement functions
	public void moveLeft() {
		moveDir(Direction.LEFT);
	}
	public void moveDown() {
		moveDir(Direction.DOWN);
	}
	public void moveRight() {
		moveDir(Direction.RIGHT);
	}
	public void moveUp() {
		moveDir(Direction.UP);
	}
	public void moveDir(Direction dir) {
		GPoint loc = getGridLocation();
		switch (dir) {
			case LEFT:
				if (!grid.getLeftWall(loc)) {
					this.move(-movementAmount, 0);
				}
				break;
			case DOWN:
				if (!grid.getDownWall(this.getGridLocation())) {
					this.move(0, movementAmount);
				}
				break;
			case UP:
				if (!grid.getUpWall(loc)) {
					this.move(0, -movementAmount);
				}
				break;
			case RIGHT:
				if (!grid.getRightWall(loc)) {
					this.move(movementAmount, 0);
				}
				break;
		}
	}

	/**
	 * Moves the image to place the center of the image at its location (at the
	 * top-left anchor)
	 * 
	 * TODO: Use GCompound
	 */
	public void offsetLocation() {
		double x = this.getWidth();
		double y = this.getHeight();
		this.move(-x/2, -y/2);
	}
}
