package edu.pacific.comp55;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

import acm.graphics.GLabel;
import acm.graphics.GLine;
import acm.graphics.GObject;
import acm.graphics.GPoint;
import acm.graphics.GRect;

public class ReactorMinigame extends MinigameClass {

    // Constants
    private static final double WIDTH = 400;
    private static final double HEIGHT = 500;
    private static final double MARGIN = 30;
    private static final double CIRC_SIZE = 10;
    private static final double SNAP_DIST = 20;
    private static final ArrayList<ShipSystems> SYSTEM_TERMINALS = new ArrayList<>();
    static {
        SYSTEM_TERMINALS.add(ShipSystems.ENGINE);
        SYSTEM_TERMINALS.add(ShipSystems.MINIGUN);
        SYSTEM_TERMINALS.add(ShipSystems.RADAR);
        SYSTEM_TERMINALS.add(ShipSystems.AIRLOCK);
        SYSTEM_TERMINALS.add(ShipSystems.OXYGEN);
    }

    private GLine line;
    private boolean isStartSnapped = false;
    private boolean isEndSnapped = false;
    private ArrayList<CenteredGOval> startTerminals;
    private HashMap<CenteredGOval, ShipSystems> endTerminals;
    private ArrayList<GLabel> labels;
    private ArrayList<GLine> connections;

    // Static variables for connection counts
    static int enginePower = 0;
    static int weaponPower = 0;
    static int radarPower = 0;
    static int airlockPower = 0;
    static int oxygenPower = 0;

    public ReactorMinigame(Main program) {
        super(program, WIDTH, HEIGHT);

        startTerminals = new ArrayList<CenteredGOval>();
        endTerminals = new HashMap<CenteredGOval, ShipSystems>();
        connections = new ArrayList<GLine>();

        startTerminals = createPoints(true, 10);
        endTerminals = createEndPoints(SYSTEM_TERMINALS);
        labels = createLabels();

        pushPoints(startTerminals);
        pushPoints(endTerminals.keySet());
        pushLabels(labels);

        line = new GLine(0, 0, 0, 0);
        line.setVisible(false);
        push(line);
    }

    private ArrayList<CenteredGOval> createPoints(boolean isLeft, int count) {

        GRect container = super.container;
        ArrayList<CenteredGOval> array = new ArrayList<CenteredGOval>();

        double x = calculateCircleX(isLeft);

        for (int i = 0; i < count; i++) {
            CenteredGOval circle = new CenteredGOval(CIRC_SIZE, CIRC_SIZE);
            circle.setFilled(true);

            // Calculation for y location to produce evenly-spaced dots
            double offsetY = container.getHeight() * (i + 1) / (count + 1);
            double y = container.getY() + offsetY;

            circle.setLocation(x, y);

            // Offset location to be centered
            circle.move(-CIRC_SIZE/2, -CIRC_SIZE/2);
            array.add(circle);
        }

        return array;
    }

    private HashMap<CenteredGOval, ShipSystems> createEndPoints(ArrayList<ShipSystems> systems) {
        GRect container = super.container;
        HashMap<CenteredGOval, ShipSystems> hash = new HashMap<CenteredGOval, ShipSystems>();

        double x = calculateCircleX(false);

        int count = systems.size();
        for (int i = 0; i < count; i++) {
            CenteredGOval circle = new CenteredGOval(CIRC_SIZE, CIRC_SIZE);
            circle.setFilled(true);

            // Calculation for y location to produce evenly-spaced dots
            double offsetY = container.getHeight() * (i + 1) / (count + 1);
            double y = container.getY() + offsetY;

            circle.setLocation(x, y);

            // Offset location to be centered
            circle.move(-CIRC_SIZE/2, -CIRC_SIZE/2);

            ShipSystems system = systems.get(i);
            hash.put(circle, system);
        }

        return hash;
    }

    private ArrayList<GLabel> createLabels() {
        ArrayList<GLabel> labels = new ArrayList<GLabel>();

        for (CenteredGOval terminal : endTerminals.keySet()) {
            ShipSystems system = endTerminals.get(terminal);
            String text = system.getString();

            GPoint location = terminal.getLocation();

            GLabel label = new GLabel(text);
            label.setLocation(location);
            label.move(-20, 30);
            labels.add(label);
        }

        return labels;
    }

    private double calculateCircleX(boolean leftSide) {
        if (leftSide) {
            return container.getX() + MARGIN;
        } else {
            return container.getX() + container.getWidth() - MARGIN;
        }
    }

    private void pushPoints(ArrayList<CenteredGOval> array) {
        for (CenteredGOval element : array) {
            push(element);
        }
    }

    private void pushPoints(Set<CenteredGOval> set) {
        for (GObject object : set) {
            push(object);
        }
    }

    private void pushLabels(ArrayList<GLabel> array) {
        for (GLabel label : array) {
            push(label);
        }
    }

    private CenteredGOval snapToOval(double x, double y, ArrayList<CenteredGOval> points) {
        for (CenteredGOval point : points) {
            double pointX = point.getX() + CIRC_SIZE/2;
            double pointY = point.getY() + CIRC_SIZE/2;
            GPoint p1 = new GPoint(pointX, pointY);
            GPoint p2 = new GPoint(x, y);

            double dist = getDistanceBetweenPoints(p1, p2);

            if (dist < SNAP_DIST) {
                return point;
            }
        }
        return null;
    }

    private CenteredGOval snapToOval(double x, double y, Set<CenteredGOval> points) {
        for (CenteredGOval point : points) {
            double pointX = point.getX() + CIRC_SIZE/2;
            double pointY = point.getY() + CIRC_SIZE/2;
            GPoint p1 = new GPoint(pointX, pointY);
            GPoint p2 = new GPoint(x, y);

            double dist = getDistanceBetweenPoints(p1, p2);

            if (dist < SNAP_DIST) {
                return point;
            }
        }
        return null;
    }

    private double getDistanceBetweenPoints(GPoint p1, GPoint p2) {
        double x1 = p1.getX();
        double y1 = p1.getY();
        double x2 = p2.getX();
        double y2 = p2.getY();
        return Math.hypot(x1-x2, y1-y2);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        line.setVisible(true);
        line.setColor(Color.BLACK);
        double x = e.getX();
        double y = e.getY();

        // Test for right-click
        if (e.getButton() == 3) {
            line.setColor(Color.RED);
            line.setStartPoint(x, y);
            line.setEndPoint(x, y);
            isStartSnapped = false;
            isEndSnapped = false;
            return;
        }

        CenteredGOval snapStart = snapToOval(x, y, startTerminals);
        if (snapStart == null) {
            line.setStartPoint(x, y);
            isStartSnapped = false;
        } else {
            line.setStartPoint(snapStart.getX(), snapStart.getY());
            isStartSnapped = true;
        }

        line.setEndPoint(x, y);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        double x = e.getX();
        double y = e.getY();

        if (line.getColor() == Color.RED) {
            line.setEndPoint(x, y);
            return;
        }

        CenteredGOval snapEnd = snapToOval(x, y, endTerminals.keySet());
        if (snapEnd == null) {
            line.setEndPoint(x, y);
            isEndSnapped = false;
        } else {
            line.setEndPoint(snapEnd.getX(), snapEnd.getY());
            isEndSnapped = true;
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        GLine newLine = (GLine) line.clone();

        if (isStartSnapped && isEndSnapped) {
            createConnection(newLine);
        }

        // Handle cutting
        // Avoid java.util.ConcurrentModificationException
        ArrayList<GLine> connectionsToBeRemoved = new ArrayList<GLine>();
        if (line.getColor() == Color.RED) {
            for (GLine existingLine : connections) {
                if (linesIntersecting(existingLine, newLine)) {
                    connectionsToBeRemoved.add(existingLine);
                }
            }
        }

        // Remove existing line if starting at a terminal that already has a
        // connection

        for (GLine existingLine : connections) {

            if (existingLine == newLine) {
                continue;
            }

            GPoint p1 = existingLine.getStartPoint();
            GPoint p2 = newLine.getStartPoint();
            double dist = getDistanceBetweenPoints(p1, p2);
            if (dist < 1.0d) {
                connectionsToBeRemoved.add(existingLine);
            }
        }

        for (GLine connection : connectionsToBeRemoved) {
            removeConnection(connection);
        }

        line.setVisible(false);
        calculatePower();
    }

    private void calculatePower() {
        for (CenteredGOval terminal : endTerminals.keySet()) {
            ShipSystems system = endTerminals.get(terminal);

            int power = 0;
            for (GLine wire : connections) {
                if (wire.getBounds().intersects(terminal.getBounds())) {
                    power ++;
                }
            }
            switch (system) {
                case AIRLOCK:
                    airlockPower = power;
                    break;
                case ENGINE:
                    enginePower = power;
                    break;
                case HELM:
                    break;
                case MINIGUN:
                    weaponPower = power;
                    break;
                case OXYGEN:
                    oxygenPower = power;
                    break;
                case RADAR:
                    radarPower = power;
                    break;
                case REACTOR:
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Adds a given GLine to both the GraphicsProgram and the lines
     * ArrayList
     * @param line
     */
    private void createConnection(GLine line) {
        add(line);
        connections.add(line);
    }

    /**
     * Removes a given GLine from both the GraphicsProgram and the lines
     * ArrayList
     * @param line
     */
    private void removeConnection(GLine line) {
        remove(line);
        connections.remove(line);
    }

    /**
     * Returns a boolean value if two given GLines intersect each other. The
     * order of lines given does not change the result.
     * @param line1
     * @param line2
     * @return isIntersecting
     */
    private boolean linesIntersecting(GLine line1, GLine line2) {
        GPoint start1 = line1.getStartPoint();
        GPoint end1 = line1.getEndPoint();
        GPoint start2 = line2.getStartPoint();
        GPoint end2 = line2.getEndPoint();
        return intersect(start1, end1, start2, end2);
    }

    private static int orientation(GPoint p, GPoint q, GPoint r) {
        // Code taken from StackOverflow
        // https://stackoverflow.com/a/25831720
        double val = (q.getY() - p.getY()) * (r.getX() - q.getX())
                - (q.getX() - p.getX()) * (r.getY() - q.getY());

        if (val == 0.0)
            return 0; // colinear
        return (val > 0) ? 1 : 2; // clock or counterclock wise
    }

    private static boolean intersect(GPoint p1, GPoint q1, GPoint p2, GPoint q2) {
        // Code taken from StackOverflow
        // https://stackoverflow.com/a/25831720

        int o1 = orientation(p1, q1, p2);
        int o2 = orientation(p1, q1, q2);
        int o3 = orientation(p2, q2, p1);
        int o4 = orientation(p2, q2, q1);

        if (o1 != o2 && o3 != o4)
            return true;

        return false;
    }
}
