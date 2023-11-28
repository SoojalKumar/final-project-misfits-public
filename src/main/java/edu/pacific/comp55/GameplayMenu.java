package edu.pacific.comp55;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import org.checkerframework.checker.units.qual.s;
import org.checkerframework.framework.qual.Unused;

import acm.graphics.GImage;
import acm.graphics.GLine;
import acm.graphics.GObject;
import acm.graphics.GPoint;
import acm.graphics.GRect;
import acm.graphics.GRectangle;

public class GameplayMenu extends MenuClass {

    private ShipGrid grid;
    private PlayerSprite player;
    private ShipSprite ship;
    private GLine centerLine;
    private boolean isShipAllowedMoving = false;
    private ArrayList<Obstacle> obstacles;
    private int obstacleCounter = 100;
    private GImage bg;
    private GRect bg2;

    private GRect shipSpriteCollision;
    public GameplayMenu(Main program) {
        super(program);

        // Initialize elements
        player = new PlayerSprite(program);
        ship = new ShipSprite(program, 5.0d);
        grid = new ShipGrid(program);

        player.setLocation(250, 350);
        ship.setSize(50, 50);
        ship.setLocation(Main.PROGRAM_WIDTH * 3/4, Main.CENTER_Y);
        player.setGrid(grid);
        grid.setPlayer(player);

        this.centerLine = new GLine(Main.CENTER_X, 0, Main.CENTER_X, Main.PROGRAM_HEIGHT);

        obstacles = new ArrayList<Obstacle>();

        // Debugging for ShipSprite hitbox
        shipSpriteCollision = new GRect(0, 0);
        shipSpriteCollision.setColor(Color.RED);

        pushElements();

        bg = new GImage("images//spr_background_space.png");
        push(bg);
        bg.setLocation(Main.CENTER_X, 0);

        bg2 = new GRect(Main.PROGRAM_WIDTH / 2, Main.PROGRAM_HEIGHT);
        push(bg2);
        bg2.setFilled(true);
    }

    private void pushElements() {
        push(player);
        push(ship);
        push(centerLine);
        push(shipSpriteCollision);
    }

    // Override the load function to additionally draw the grid image
    @Override
    public void load() {
        grid.draw();
        for (GObject element : super.UIElements) {
            program.add(element);
        }
        grid.setPlayerPosition();
    }

    /*
     * Set ship target on mouse click
     */
    @Override
    public void mousePressed(MouseEvent e) {
        // Enable ship movement on first mouse down of the menu
        isShipAllowedMoving = true;
        GPoint location = new GPoint(e.getX(), e.getY());
		ship.setTargetLocation(location);
    }


    /*
     * Constantly update target location to be the cursor's position when it is
     * being dragged left-clicked
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        if (!isShipAllowedMoving) {
            return;
        }
        GPoint location = new GPoint(e.getX(), e.getY());
		ship.setTargetLocation(location);
    }

    @Override
    public void keyPressed(KeyEvent e) {

		// This movement logic used this StackOverflow question
		// https://stackoverflow.com/q/10907116
		int key = e.getKeyCode();
		switch (key) {
			case KeyEvent.VK_W:
			case KeyEvent.VK_UP:
			 	player.moveUp();
				break;
			case KeyEvent.VK_A:
			case KeyEvent.VK_LEFT:
				player.moveLeft();
				break;
			case KeyEvent.VK_S:
			case KeyEvent.VK_DOWN:
			 	player.moveDown();
				break;
			case KeyEvent.VK_D:
			case KeyEvent.VK_RIGHT:
				player.moveRight();
				break;
		}
    }

    @Override
    public void update() {
        player.animate();
        shipSpriteCollision.setBounds(ship.getIntendedBounds());
        bg.sendToBack();
        bg2.sendToBack();

        // Stop ship movement if about to cross center line
        if (!ship.getIntendedBounds().intersects(centerLine.getBounds())) {
            ship.updateLocation();
        }

        // Create a new obstacle only if the number of existing obstacles is below a certain threshold
        if (obstacles.size() < 5 && obstacleCounter > 100) { // Example: maximum of 5 obstacles
            Obstacle newObstacle = new Obstacle(this, ship, 1.0d); // Adjust speed as needed
            obstacles.add(newObstacle);
            obstacleCounter = 0;
        }

        // Patch solution for not being able to remove objects while iterating
        // through the same array
        ArrayList<Obstacle> toBeRemoved = new ArrayList<Obstacle>();

        for (Obstacle obstacle : obstacles) {
            obstacle.update();
            if (obstacle.isCollidingShip()) {
                this.remove(obstacle);
                toBeRemoved.add(obstacle);
            }
        }
        for (Obstacle obstacle : toBeRemoved) {
            obstacles.remove(obstacle);
        }

        // System.out.println(obstacleCounter);
        obstacleCounter++;
    }

    @Override
    public void interact() {
        ShipSystem system = grid.getSystemAtPlayer();

        if (system == null) {
            return;
        }

        switch (system) {
            case REACTOR:
                program.menuManager.loadReactor();
                // Unloading handled within the minigame
                break;
            case AIRLOCK:
                program.menuManager.loadAirlock();
                break;
            default:
                break;
        }
    }

    // private boolean isColliding() {
    //     GRectangle shipBounds = ship.getBounds();
    //     for (GObject gObject : super.UIElements) {
    //         GRectangle objBounds = gObject.getBounds();

    //         // Exclude checking for collisions with itself
    //         if (gObject == ship) {
    //             continue;
    //         }
    //         if (shipBounds.intersects(objBounds)) {
    //             return true;
    //         }
    //     }
    //     return false;
    // }

}
