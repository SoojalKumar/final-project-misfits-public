package edu.pacific.comp55;

import acm.graphics.GMath;
import acm.graphics.GPoint;
import java.awt.Point;

/**
 * This class exists to ensure that pixelLocations using GPoints and
 * gridCoordinates are not confused for each other.
 *
 * Functionally identical to a GPoint, but prints warning if x and y values
 * exceed the amount of grid squares within ShipGrid.
 */
public class GridCoord extends GPoint {
    private double x;
    private double y;

    public GridCoord() {
        this(0.0, 0.0);
    }

    public GridCoord(double x, double y) {
        setX(x);
        setY(y);
    }

    public GridCoord(GPoint p) {
        this(p.getX(), p.getY());
    }

    public GridCoord(Point p) {
        this((double) p.x, (double) p.y);
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void setLocation(double x, double y) {
        setX(x);
        setY(y);
    }

    private void setX(double x) {
        if (x > ShipGrid.X_SQUARES || x < 0) {
            System.out.println("GRID X COORDINATE OUTSIDE GRID!");
        }
        this.x = x;
    }

    private void setY(double y) {
        if (y > ShipGrid.Y_SQUARES || y < 0) {
            System.out.println("GRID Y COORDINATE OUTSIDE GRID!");
        }
        this.y = y;
    }

    public void setLocation(GPoint p) {
        this.setLocation(p.getX(), p.getY());
    }

    public GPoint getLocation() {
        return new GPoint(this.x, this.y);
    }

    public void translate(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    public Point toPoint() {
        return new Point(GMath.round(this.x), GMath.round(this.y));
    }

    // public String toString() {
    // return "GPoint(" + GObject.dts(this.x) + ", " + GObject.dts(this.y) + ")";
    // }

    @Deprecated
    public int hashCode() {
        return (new Float((float) this.x)).hashCode() ^ 37 * (new Float((float) this.y)).hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GPoint)) {
            return false;
        } else {
            GPoint pt = (GPoint) obj;
            return (float) this.x == (float) pt.getX() && (float) this.y == (float) pt.getY();
        }
    }
}
