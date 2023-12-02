package edu.pacific.comp55;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import acm.graphics.GDimension;
import acm.graphics.GLine;
import acm.graphics.GObject;
import acm.graphics.GPoint;
import acm.graphics.GRect;
import acm.graphics.GRectangle;

public class GameplayMenu extends MenuClass {

    public static final String RAY_FILE = "images/arc.png";

    private ShipGrid grid;
    private PlayerSprite player;
    private ShipSprite ship;

    private boolean isShipAllowedMoving = false;
    private ArrayList<Obstacle> obstacles;
    private int obstacleCounter = 100;
    private CenteredImageClass spaceBackground;
    private GRect blackBackground;
    private Projectile ray;
    private StaticManager staticManager;

    public GameplayMenu(Main program) {
        super(program);

        // Initialize elements
        player = new PlayerSprite(program);
        ship = new ShipSprite(program, 0.5d);
        grid = new ShipGrid(program);
        staticManager = new StaticManager(this);

        player.setLocation(250, 350);
        ship.setSize(50, 50);
        ship.setLocation(Main.PROGRAM_WIDTH * 3/4, Main.PROGRAM_HEIGHT * 7/8);
        player.setGrid(grid);
        grid.setPlayer(player);
        ray = new Projectile(RAY_FILE);
        ray.setSpeed(3.0d);

        obstacles = new ArrayList<Obstacle>();

        pushElements();

        spaceBackground = new CenteredImageClass("images//spr_background_space.png");
        push(spaceBackground);
        spaceBackground.setLocation(Main.CENTER_X * 1.5, Main.CENTER_Y);

        blackBackground = new GRect(Main.PROGRAM_WIDTH / 2, Main.PROGRAM_HEIGHT);
        push(blackBackground);
        blackBackground.setFilled(true);
    }

    private void pushElements() {
        push(player);
        push(ship);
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
        if (e.getButton() == MouseEvent.BUTTON1) {
            // Enable ship movement on first mouse down of the menu
            isShipAllowedMoving = true;
            GPoint location = new GPoint(e.getX(), e.getY());
            ship.setTargetLocation(location);
        } 
        
        if (e.getButton() == MouseEvent.BUTTON3) {
            // Disallow ship movement when right-clicking
            isShipAllowedMoving = false;

            add(ray);
            ray.setLocation(ship.getLocation());
            GPoint clickPosition = new GPoint(e.getX(), e.getY());
            ray.setDirectionTowards(clickPosition);
            ray.resetSize();
        }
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
        // staticManager.sendToFront();
        // ship.sendToFront();
        player.animate();
        blackBackground.sendToBack();
        spaceBackground.sendToBack();
        staticManager.update();
        staticManager.resetRect(ship.getBounds());

        // Expand ray
        GDimension raySize = ray.getSize();
        double rayWidth = raySize.getWidth();
        double rayHeight = raySize.getHeight();
        
        // Do not allow excessive growth
        if (rayWidth < 2000) {
            ray.setSize(rayWidth+1, rayHeight+0.25);
        }
        ray.update();

        staticManager.resetRect(ray.getBounds());

        doShipLogic();

        // Create a new obstacle only if the number of existing obstacles is below a certain threshold
        if (obstacles.size() < 100 && obstacleCounter > 0) { // Example: maximum of 5 obstacles
            Obstacle newObstacle = new Obstacle(this, ship, 0.1d); // Adjust speed as needed
            obstacles.add(newObstacle);
            for (int i = 0; i < obstacles.size() + 2 + program.menuManager.getMinigameObjectCount(); i++) {
                newObstacle.sendBackward();
            }
            obstacleCounter = -100;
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

        obstacleCounter++;
    }

    /**
     * Handles collision logic and ship movement
     * 
     * Run in update() function
     */
    private void doShipLogic() {
        GRectangle intendedBounds = ship.getIntendedBounds();

        GRectangle barrier = new GRectangle();
        barrier.setSize(1, Main.PROGRAM_HEIGHT);
        barrier.setLocation(Main.CENTER_X, 0);

        // Stop ship movement if about to cross center
        if (intendedBounds.intersects(barrier)) {
            return;
        }

        ship.updateLocation();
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
            case MINIGUN:
                program.menuManager.loadMiniGun();
                break;
            case RADAR:
            	program.menuManager.loadSonar();
            	break;
            case OXYGEN:
            	program.menuManager.loadOxygen();
            default:
                break;
        }
    }
}
