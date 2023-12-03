package edu.pacific.comp55;

import acm.graphics.GDimension;
import acm.graphics.GPoint;

public class RayProjectile extends Projectile {

    public static final String RAY_FILE = "images/arc.png";
    public static final double SPEED = 2.0d;

    private boolean isIncreasingSize = false;
    public RayProjectile() {
        super(RAY_FILE);

        this.setSpeed(SPEED);
    }

    @Override
    public void update() {

        // If not on screen, do not update
        if (!isOverlappingWindow()) {
            isIncreasingSize = false;
            return;
        }

        super.update();

        if (isIncreasingSize) {
            GDimension raySize = getSize();
            double rayWidth = raySize.getWidth();
            double rayHeight = raySize.getHeight();

            this.setSize(rayWidth + 1, rayHeight + 0.25);
        }

    }

    public void shootTowards(GPoint target) {
        this.resetSize();
        super.setDirectionTowards(target);

        // Enable increasing size on initial shot
        isIncreasingSize = true;
    }

}
