package edu.pacific.comp55;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import acm.graphics.GLine;
import acm.graphics.GObject;
import acm.graphics.GPoint;

public class GameplayMenu extends MenuClass {
    private ShipGrid grid;
    private PlayerSprite player;
    private ShipSprite ship;

    public GameplayMenu(Main program) {
        super(program);

        // Initialize elements
        player = new PlayerSprite(program, grid);
        player.setLocation(250, 350);

        ship = new ShipSprite(program, "images/SpaceShip/Main Ship - Base - Full health.png", 2.0d);
        ship.setSize(50, 50);
        ship.setLocation(Main.PROGRAM_WIDTH * 3/4, Main.CENTER_Y);

        grid = new ShipGrid(program, player);
        player.setGrid(grid);

        pushElements();
    }

    private void pushElements() {
        push(player);
        push(ship);
        GLine centerLine = new GLine(Main.CENTER_X, 0, Main.CENTER_X, Main.PROGRAM_HEIGHT);
        push(centerLine);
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

    @Override
    public void mousePressed(MouseEvent e) {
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
        ship.updateLocation();
    }

}
