package edu.pacific.comp55;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import acm.graphics.GLabel;
import acm.graphics.GRect;

public class AirlockMinigame extends MinigameClass {
    public static final double WIDTH = 400;
    public static final double HEIGHT = 200;

    private ArrayList<CenteredGRect> buttons;

    private boolean isRightOpen = true;

    @SuppressWarnings("unused")
    private boolean isPressurized = false;
    private boolean isLeftOpen = false;

    private CenteredGRect leftButton = new CenteredGRect(50, 50);
    private CenteredGRect depressurizeButton = new CenteredGRect(50, 30);
    private CenteredGRect pressurizedButton = new CenteredGRect(50, 30);
    private CenteredGRect rightButton = new CenteredGRect(50, 50);

    private GLabel leftLabel;
    private GLabel pressurizeLabel;
    private GLabel depressurizeLabel;
    private GLabel rightLabel;

    public AirlockMinigame(Main program) {
        super(program, WIDTH, HEIGHT);

        buttons = new ArrayList<CenteredGRect>();

        createButtons();
        createLabels();
    }

    private void createButtons() {
        double x = super.container.getX();

        leftButton.setLocation(x + WIDTH*1/4, Main.CENTER_Y);
        depressurizeButton.setLocation(x + WIDTH*2/4, Main.CENTER_Y + 30);
        pressurizedButton.setLocation(x + WIDTH*2/4, Main.CENTER_Y - 30);
        rightButton.setLocation(x + WIDTH*3/4, Main.CENTER_Y);

        leftButton.setFilled(true);
        depressurizeButton.setFilled(true);
        pressurizedButton.setFilled(true);
        rightButton.setFilled(true);

        push(leftButton);
        push(depressurizeButton);
        push(pressurizedButton);
        push(rightButton);
        buttons.add(leftButton);
        buttons.add(depressurizeButton);
        buttons.add(pressurizedButton);
        buttons.add(rightButton);
    }

    private void createLabels() {
        leftLabel = new GLabel("Left airlock");
        pressurizeLabel = new GLabel("Pressurize");
        depressurizeLabel = new GLabel("Depressurize");
        rightLabel = new GLabel("Right airlock");

        GRect container = super.container;
        double offsetX = WIDTH*1/4;
        double x = container.getX() + offsetX;
        leftLabel.setLocation(x - leftLabel.getWidth()/2, Main.CENTER_Y - 30);

        offsetX = WIDTH*2/4;
        x = container.getX() + offsetX;
        pressurizeLabel.setLocation(x - pressurizeLabel.getWidth()/2, Main.CENTER_Y - 60);

        offsetX = WIDTH*2/4;
        x = container.getX() + offsetX;
        depressurizeLabel.setLocation(x - depressurizeLabel.getWidth()/2, Main.CENTER_Y + 0);

        offsetX = WIDTH*3/4;
        x = container.getX() + offsetX;
        rightLabel.setLocation(x - rightLabel.getWidth()/2, Main.CENTER_Y - 30);

        push(leftLabel);
        push(pressurizeLabel);
        push(depressurizeLabel);
        push(rightLabel);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        CenteredGRect clicked = getButtonAt(e);

        if (clicked == null) {
            return;
        }

        if (clicked == leftButton) {
            isLeftOpen = !isLeftOpen;
        }

        if (clicked == rightButton) {
            isRightOpen = !isRightOpen;
        }

        clicked.setFilled(true);
    }

    @Override
    public void update() {

        if (isRightOpen) {
            rightButton.setFillColor(Color.GREEN);
        } else {
            rightButton.setFillColor(Color.RED);
        }

        if (isLeftOpen) {
            leftButton.setFillColor(Color.GREEN);
        } else {
            leftButton.setFillColor(Color.RED);
        }
    }

    private CenteredGRect getButtonAt(MouseEvent e) {
        double x = e.getX();
        double y = e.getY();

        for (CenteredGRect button : buttons) {
            if (button.contains(x, y)) {
                return button;
            }
        }

        return null;
    }

    @Override
    public void interact() {
        program.menuManager.unloadAirlock();
    }

    // Testing function
    public static void main(String[] args) {
        Main program = new Main();
        program.start();
        program.menuManager.loadGame();
        program.menuManager.loadAirlock();
    }
}
