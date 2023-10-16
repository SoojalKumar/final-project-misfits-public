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

        if (intendedNextPosition().getX() > 700) return;
		this.setLocation(intendedNextPosition());

    }

    private GPoint intendedNextPosition() {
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
