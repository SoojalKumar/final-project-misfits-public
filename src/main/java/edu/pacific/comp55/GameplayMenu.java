package edu.pacific.comp55;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import acm.graphics.GImage;
import acm.graphics.GPoint;
import acm.graphics.GRectangle;

public class GameplayMenu extends MenuClass {

    public static final String BACKGROUND_IMAGE = "images/background.png";

    public static ShipGrid grid = new ShipGrid();
    private PlayerSprite player = new PlayerSprite();
    private ShipSprite ship = new ShipSprite();

    private boolean isShipAllowedMoving = false;
    private GImage backgroundImage = new GImage(BACKGROUND_IMAGE);
    private RayProjectile ray = new RayProjectile();
    private StaticManager staticManager = new StaticManager();
    private CenteredGOval targetIndicator = new CenteredGOval(10, 10);
    ObstacleManager obstacleManager = new ObstacleManager();

    public GameplayMenu(Main program) {
        super(program);

        ship.setSize(50, 50);
        ship.setLocation(Main.PROGRAM_WIDTH * 3 / 4, Main.PROGRAM_HEIGHT * 7 / 8);

        targetIndicator.setColor(Color.RED);
        targetIndicator.setLineWidth(4);

        grid.setLocation(Main.CENTER_X / 2, Main.CENTER_Y);
        player.setLocation(270, 400);

        // Hide some objects offscreen
        ray.setLocation(-100, -100);
        targetIndicator.setLocation(-100, -100);

        pushElements();
    }

    private void pushElements() {
        push(backgroundImage);
        push(obstacleManager.getObstacleCompound());
        push(staticManager.getStaticImage());
        push(ship);
        push(ray);
        push(targetIndicator);
        push(grid.getImage());
        push(player);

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
            
            if (isRayReady()) {
            	ray.setLocation(ship.getLocation());
                GPoint clickPosition = new GPoint(e.getX(), e.getY());
                ray.shootTowards(clickPosition);
                setRayReady(false);
                System.out.println("Ray was shot ");
            }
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
        player.keyPressed(e);
    }

    @Override
    public void update() {
        player.update();
        ship.update();
        staticManager.update();
        ray.update();
        obstacleManager.update();

        staticManager.resetRect(ship.getBounds());
        staticManager.resetRect(ray.getBounds());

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
