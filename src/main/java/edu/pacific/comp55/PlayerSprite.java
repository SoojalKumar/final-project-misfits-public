package edu.pacific.comp55;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class PlayerSprite extends CenteredImageClass {

	private static final String SPRITE_SHEET = "images/Player/space man.png";
	private static final int SPRITE_WIDTH = 340;
	private static final int SPRITE_HEIGHT = 500;
	private static final int ANIMATION_DELAY = 3;

	private BufferedImage spriteSheet;
	private int animation = 0;
	private float movementAmount; // Movement amount in pixels
	private int animationCounter = 0;

    public PlayerSprite(Main program) {
        super(SPRITE_SHEET);
        this.movementAmount = ShipGrid.SQUARE_SIZE;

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

		if (animationCounter > ANIMATION_DELAY) {

			int x = SPRITE_WIDTH * animation;
			int y = 0;
			int width = SPRITE_WIDTH;
			int height = SPRITE_HEIGHT;
			BufferedImage sprite = spriteSheet.getSubimage(x, y, width, height);
			this.setImage(sprite);

			animation++;
			animationCounter = 0;
		}
		animationCounter++;
	}

	public void move(Direction dir) {
		switch (dir) {
			case LEFT:
				this.move(-movementAmount, 0);
				break;
			case DOWN:
				this.move(0, movementAmount);
				break;
			case UP:
				this.move(0, -movementAmount);
				break;
			case RIGHT:
				this.move(movementAmount, 0);
				break;
		}
	}
}
