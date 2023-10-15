import acm.graphics.GImage;
import acm.graphics.GPoint;

public class playerSprite extends GImage {

    private boolean movingUp;
	private boolean movingLeft;
	private boolean movingDown;
	private boolean movingRight;
    private double movementSpeed;
    private GPoint currentLocation;

    public playerSprite(String image, double movementSpeed) {
        super(image);
        this.movementSpeed = movementSpeed;
        currentLocation = this.getLocation();
    }
    
    public void updatePosition(boolean movingUp, boolean movingLeft, boolean movingDown, boolean movingRight) {
        currentLocation = this.getLocation();
        this.movingUp = movingUp;
        this.movingLeft = movingLeft;
        this.movingDown = movingDown;
        this.movingRight = movingRight;

        System.out.println(this.getLocation());
        if (intendedNextPosition().getX() > 700) return;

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

    private GPoint intendedNextPosition() {
        double x = currentLocation.getX();
        double y = currentLocation.getY();


		if (!(movingUp && movingDown)) {
			if (movingUp) {
                y -= movementSpeed;
			}
			if (movingDown) {
                y += movementSpeed;
			}
		}
		if (!(movingLeft && movingRight)) {
			if (movingLeft) {
                x -= movementSpeed;
			}
			if (movingRight) {
                x += movementSpeed;
			}
		}

        return new GPoint(x, y);
    }

	private void moveUp() {
        this.setLocation(currentLocation.getX(), currentLocation.getY() - movementSpeed);
	}
	private void moveLeft() {
        this.setLocation(currentLocation.getX() - movementSpeed, currentLocation.getY());
	}
	private void moveDown() {
        this.setLocation(currentLocation.getX(), currentLocation.getY() + movementSpeed);
	}
	private void moveRight() {
        this.setLocation(currentLocation.getX() + movementSpeed, currentLocation.getY());
	}

    
}
