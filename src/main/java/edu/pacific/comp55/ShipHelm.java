package edu.pacific.comp55;

import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.Timer;

public class ShipHelm extends GraphicsProgram {
    // Constants
    private static final int MAX_HEALTH = 100;
    private static final int BAR_WIDTH = 200;
    private static final int BAR_HEIGHT = 20;
    private static final int BAR_PADDING = 2; // Padding for the inner bar
    private static final int HEALTH_DECREASE_RATE = 1; // How much health decreases per interval
    private static final int TIMER_DELAY = 1000; // Delay in milliseconds (1000 ms = 1 second)

    // Health variable
    private int health = MAX_HEALTH;

    // Health bar rectangles
    private GRect healthBarBackground;
    private GRect healthBarForeground;
    private Timer healthTimer; // Timer to decrease health over time

    public void init() {
        setSize(400, 300); // Set the size of the window

        // Initialize health bar background (empty part)
        healthBarBackground = new GRect(BAR_WIDTH, BAR_HEIGHT);
        healthBarBackground.setFilled(true);
        healthBarBackground.setFillColor(Color.BLACK);

        // Initialize health bar foreground (filled part)
        healthBarForeground = new GRect(BAR_WIDTH - 2 * BAR_PADDING, BAR_HEIGHT - 2 * BAR_PADDING);
        healthBarForeground.setFilled(true);
        updateHealthBar(); // Update the health bar based on initial health

        // Add the health bars to the center of the window
        add(healthBarBackground, (getWidth() - BAR_WIDTH) / 2.0, (getHeight() - BAR_HEIGHT) / 2.0);
        add(healthBarForeground, (getWidth() - BAR_WIDTH) / 2.0 + BAR_PADDING, (getHeight() - BAR_HEIGHT) / 2.0 + BAR_PADDING);

        // Add key listener for interactive testing
        addKeyListeners();

        // Set up a timer to decrease health over time
        healthTimer = new Timer(TIMER_DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (health > 0) {
                    updateHealth(health - HEALTH_DECREASE_RATE);
                } else {
                    healthTimer.stop(); // Stop the timer if health reaches 0
                }
            }
        });
        healthTimer.start(); // Start the timer
    }

    @Override
    public void run() {
        // Main execution of the program
    }

    // Method to update the health and the health bar
    public void updateHealth(int newHealth) {
        health = Math.max(0, Math.min(newHealth, MAX_HEALTH)); // Ensure health is within 0 and 100
        updateHealthBar();
    }

    // Update the health bar display based on current health
    private void updateHealthBar() {
        double width = (double) health / MAX_HEALTH * (BAR_WIDTH - 2 * BAR_PADDING);
        healthBarForeground.setSize(width, BAR_HEIGHT - 2 * BAR_PADDING);

        // Optional: change color based on health
        if (health > 75) {
            healthBarForeground.setColor(Color.GREEN);
        } else if (health > 25) {
            healthBarForeground.setColor(Color.YELLOW);
        } else {
            healthBarForeground.setColor(Color.RED);
        }
    }

    // Handle key press events to test the health bar
    public void keyPressed(KeyEvent e) {
        if (e.getKeyChar() == 'i') { // When 'i' is pressed, increase health
            updateHealth(health + 10);
        }
    }

    public static void main(String[] args) {
        new ShipHelm().start();
    }
}