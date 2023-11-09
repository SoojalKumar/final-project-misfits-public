package edu.pacific.comp55;

import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import java.awt.Color;
import java.awt.event.KeyEvent;

public class ShipHelm extends GraphicsProgram {
    // Constants
    private static final int MAX_HEALTH = 100;
    private static final int BAR_WIDTH = 200;
    private static final int BAR_HEIGHT = 50;

    // Health variable
    private int health = 100;

    // Health bar rectangle
    private GRect healthBar;

    public void init() {
        setSize(400, 300); // Set the size of the window

        // Initialize health bar
        healthBar = new GRect(0, 0, BAR_WIDTH, BAR_HEIGHT);
        healthBar.setFilled(true);
        updateHealthBar(); // Update the health bar based on initial health

        // Add the health bar to the center of the window
        add(healthBar, (getWidth() - BAR_WIDTH) / 2.0, (getHeight() - BAR_HEIGHT) / 2.0);

        // Add key listener for interactive testing
        addKeyListeners();
    }

    @Override
    public void run() {
        // Main execution of the program
        // For testing, health updates are handled in keyPressed
    }

    // Method to update the health and the health bar
    public void updateHealth(int newHealth) {
        health = Math.max(0, Math.min(newHealth, MAX_HEALTH)); // Ensure health is within 0 and 100
        updateHealthBar();
    }

    // Update the health bar display based on current health
    private void updateHealthBar() {
        double width = (double) health / MAX_HEALTH * BAR_WIDTH;
        healthBar.setSize(width, BAR_HEIGHT);

        // Optional: change color based on health
        if (health > 75) {
            healthBar.setColor(Color.GREEN);
        } else if (health > 25) {
            healthBar.setColor(Color.YELLOW);
        } else {
            healthBar.setColor(Color.RED);
        }
    }

    // Handle key press events to test the health bar
    public void keyPressed(KeyEvent e) {
        if (e.getKeyChar() == 'h') {
            updateHealth(health - 10); // Decrease health by 10 every time 'h' is pressed
        }
    }

    public static void main(String[] args) {
        new ShipHelm().start();
    }
}
