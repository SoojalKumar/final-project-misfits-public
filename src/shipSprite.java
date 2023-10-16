import acm.graphics.GImage;
import acm.graphics.GObject;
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

		targetLocation = new GPoint(this.getX(), this.getY());
    }

    public void updateLocation() {
        currentLocation = this.getLocation();

		double currentX = currentLocation.getX();
		double currentY = currentLocation.getY();
		double targetX = targetLocation.getX();
		double targetY = targetLocation.getY();
        double angle = Math.atan2(targetY - currentY, targetX - currentX);
		

		this.setLocation(currentLocation.getX() + Math.cos(angle), currentLocation.getY() + Math.sin(angle));
    }

	public void setTargetLocation(GPoint location) {
		this.targetLocation = location;
	}
}
