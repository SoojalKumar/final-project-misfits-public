package edu.pacific.comp55;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import acm.graphics.GPoint;
import acm.graphics.GRect;
import acm.graphics.GRectangle;

public class GameplayMenu extends MenuClass {

    public static final String BACKGROUND_IMAGE = "images//spr_background_space.png";
    public static final double SHIP_SPEED_FACTOR = 0.33d;

    private ShipGrid grid;
    private PlayerSprite player;
    private ShipSprite ship;

    private boolean isShipAllowedMoving = false;
    private ArrayList<Obstacle> obstacles;
    private int obstacleCounter = 100;
    private CenteredImageClass spaceBackground;
    private GRect blackBackground;
    private RayProjectile ray;
    private StaticManager staticManager;
    private CenteredGOval targetIndicator = new CenteredGOval(10, 10);

    public GameplayMenu(Main program) {
        super(program);

        // Initialize elements
        player = new PlayerSprite(program);
        ship = new ShipSprite(program, 0.5d);
        grid = new ShipGrid();
        obstacles = new ArrayList<Obstacle>();
        staticManager = new StaticManager(this);
        ray = new RayProjectile();
        spaceBackground = new CenteredImageClass(BACKGROUND_IMAGE);
        blackBackground = new GRect(Main.PROGRAM_WIDTH / 2, Main.PROGRAM_HEIGHT);

        ship.setSize(50, 50);
        ship.setLocation(Main.PROGRAM_WIDTH * 3 / 4, Main.PROGRAM_HEIGHT * 7 / 8);

        targetIndicator.setColor(Color.RED);
        targetIndicator.setLineWidth(4);

        grid.setLocation(Main.CENTER_X / 2, Main.CENTER_Y);
        player.setLocation(270, 400);
        // player.setLocation(grid.convertGridToPixel(4, 6));
        spaceBackground.setLocation(Main.CENTER_X * 1.5, Main.CENTER_Y);
        blackBackground.setFilled(true);

        pushElements();
    }

    private void pushElements() {
        // Right side
        push(spaceBackground);
        push(ray);
        push(staticManager.getStaticImage());
        push(ship);
        push(targetIndicator);

        // Left side
        push(blackBackground);
        push(grid.getImage());
        push(player);
    }

    @Override
    public void load() {
        super.load();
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
            targetIndicator.setLocation(location);

            if (ReactorMinigame.enginePower == 0) {
                System.out.println("Engine has no power!");
            }
        }

        if (e.getButton() == MouseEvent.BUTTON3) {
            // Disallow ship movement when right-clicking
            isShipAllowedMoving = false;

            ray.setLocation(ship.getLocation());
            GPoint clickPosition = new GPoint(e.getX(), e.getY());
            ray.shootTowards(clickPosition);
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
        Direction intendedDirection = null;
        switch (key) {
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                intendedDirection = Direction.UP;
                break;
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                intendedDirection = Direction.LEFT;
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                intendedDirection = Direction.DOWN;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                intendedDirection = Direction.RIGHT;
                break;
            default:
                intendedDirection = null;
        }

        if (intendedDirection == null) {
            return;
        }

        if (grid.canObjectMove(player.getLocation(), intendedDirection)) {
            player.move(intendedDirection);
        }
    }

    @Override
    public void update() {
        player.animate();
        staticManager.update();
        staticManager.resetRect(ship.getBounds());

        ray.update();

        staticManager.resetRect(ray.getBounds());

        doShipLogic();

        // Create a new obstacle only if the number of existing obstacles is below a
        // certain threshold
        if (obstacleCounter > 0) {
            Obstacle newObstacle = new Obstacle(this, ship, 0.1d); // Adjust speed as needed
            obstacles.add(newObstacle);

            int minigameObjCount = program.menuManager.getMinigameObjectCount();
            for (int i = 0; i < obstacles.size() + minigameObjCount + 3; i++) {
                newObstacle.sendBackward();
            }
            newObstacle.sendBackward();
            newObstacle.sendBackward();
            obstacleCounter = -200;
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
        // Update speed based on power
        ship.setSpeed(ReactorMinigame.enginePower * SHIP_SPEED_FACTOR);


        // Collision checking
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
        GridCoord playerCoord = grid.convertPixelToGrid(player.getLocation());
        ShipSystems system = grid.getSystemAt(playerCoord);

        if (system == null) {
            return;
        }

        program.menuManager.loadMinigame(system);
    }
}
