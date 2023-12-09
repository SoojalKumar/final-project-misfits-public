package edu.pacific.comp55;

import acm.graphics.GRect;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

public class ShipHelm {
    // Constants
    private static final int MAX_HEALTH = 100;
    private static final int MAX_OXYGEN = 100;
    public static final int BAR_WIDTH = 200; // Now this is accessible from Main
    private static final int BAR_HEIGHT = 20;
    private static final int BAR_PADDING = 2;
    private static final int OXYGEN_DECREASE_RATE = 50; // Decrease oxygen by 2
    private static final int TIMER_DELAY = 2000; // Oxygen timer delay in milliseconds for slow depletion

    // Instance variables for health and oxygen
    private int health = MAX_HEALTH;
    private int oxygen = MAX_OXYGEN;

    // Bar rectangles
    private GRect healthBarForeground;
    private GRect oxygenBarForeground;

    private Timer oxygenTimer; // Timer for oxygen depletion
	private Main program;

    public ShipHelm(Main program) {
        this.program = program;
        createHealthBar();
        createOxygenBar();
        startOxygenTimer();
    }

    
    private void createHealthBar() {
        healthBarForeground = new GRect(BAR_WIDTH - 2 * BAR_PADDING, BAR_HEIGHT - 2 * BAR_PADDING);
        healthBarForeground.setFilled(true);
        healthBarForeground.setFillColor(Color.GREEN);
    }

    private void createOxygenBar() {
        oxygenBarForeground = new GRect(BAR_WIDTH - 2 * BAR_PADDING, BAR_HEIGHT - 2 * BAR_PADDING);
        oxygenBarForeground.setFilled(true);
        oxygenBarForeground.setFillColor(Color.BLUE);
    }

    private void startOxygenTimer() {
        if (oxygenTimer != null && oxygenTimer.isRunning()) {
            oxygenTimer.stop();
        }

        oxygenTimer = new Timer(TIMER_DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (oxygen > 0) {
                    setOxygen(oxygen - OXYGEN_DECREASE_RATE);
                } else {
                    oxygenTimer.stop();
                }
            }
        });

        oxygenTimer.start();
    }
    
    public void resetOxygenLevel() {
        setOxygen(MAX_OXYGEN); // Reset oxygen to maximum
    }

    
    public void setHealth(int newHealth) {
        health = Math.max(0, Math.min(newHealth, MAX_HEALTH));
        updateHealthBar();
    }

    private void updateHealthBar() {
        double width = (double) health / MAX_HEALTH * (BAR_WIDTH - 2 * BAR_PADDING);
        healthBarForeground.setSize(width, BAR_HEIGHT - 2 * BAR_PADDING);
        // Update color based on health if needed
    }

    public void setOxygen(int newOxygen) {
        oxygen = Math.max(0, Math.min(newOxygen, MAX_OXYGEN));
        updateOxygenBar();
    }

    private void updateOxygenBar() {
        double width = (double) oxygen / MAX_OXYGEN * (BAR_WIDTH - 2 * BAR_PADDING);
        oxygenBarForeground.setSize(width, BAR_HEIGHT - 2 * BAR_PADDING);
    }

    public void decreaseHealth() {
        if (isOxygenDepleted()) {
            setHealth(0);
            Main mainProgram = program; // Reference to the main program
            mainProgram.gameOver(); // Call the gameOver method
        } else {
            int healthDecrement = 10;
            setHealth(health - healthDecrement);
        }
    }



    public boolean isOxygenDepleted() {
        return oxygen <= 0;
    }

 

    // Getters for the bar foregrounds to add them to the graphics program
    public GRect getHealthBarForeground() {
        return healthBarForeground;
    }

    public GRect getOxygenBarForeground() {
        return oxygenBarForeground;
    }

	public int getOxygenLevel() {
		return oxygen;
	}
}
