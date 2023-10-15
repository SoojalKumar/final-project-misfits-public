import acm.graphics.GImage;

public class playerSprite extends GImage {

    private double movementSpeed;

    public playerSprite(String image, double movementSpeed) {
        super(image);
        this.movementSpeed = movementSpeed;
    }
    
    public void updatePosition(boolean movingUp, boolean movingLeft, boolean movingDown, boolean movingRight) {
		// Null movement check
		if (!(movingUp && movingDown)) {
			if (movingUp) {
				moveUp();
			}
			if (movingDown) {
				moveDown();
			}
		}
		if (!(movingLeft && movingRight)) {
			if (movingLeft) {
				moveLeft();
			}
			if (movingRight) {
				moveRight();
			}
		}
    }

	private void moveUp() {
		this.translate(0, -movementSpeed);
	}
	private void moveLeft() {
		this.translate(-movementSpeed, 0);
	}
	private void moveDown() {
		this.translate(0, movementSpeed);
	}
	private void moveRight() {
		this.translate(movementSpeed, 0);
	}

    
}
