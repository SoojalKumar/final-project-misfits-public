import acm.graphics.GImage;
import acm.graphics.GPoint;
import java.lang.Math;

public class shipSprite extends GImage {

	private mainClass program;
    private double movementSpeed;
    private GPoint currentLocation;
	private GPoint targetLocation;

    public shipSprite(mainClass program, String image, double movementSpeed) {
        super(image);
		this.program = program;
        this.movementSpeed = movementSpeed;

		// Set the ship's target location to where it's initial position
		targetLocation = new GPoint(this.getX(), this.getY());
    }

    public void updateLocation() {
        currentLocation = this.getLocation();

		// Use trigonometry to move ship in a straight line at
		// a constant speed towards the target location
		double currentX = currentLocation.getX();
		double currentY = currentLocation.getY();
		double targetX = targetLocation.getX();
		double targetY = targetLocation.getY();
		double diffX = targetX - currentX;
		double diffY = targetY - currentY;

		// Do not change position if close enough to the target point
		if (Math.sqrt(diffX * diffX + diffY * diffY) < (movementSpeed + 1)) {
			return;
		}

        double angle = Math.atan2(diffY, diffX);
		double moveX = Math.cos(angle) * this.movementSpeed;
		double moveY = Math.sin(angle) * this.movementSpeed;

		this.setLocation(currentX + moveX, currentY + moveY);

		
    }

	public void setTargetLocation(GPoint location) {
		this.targetLocation = location;
	}
}
