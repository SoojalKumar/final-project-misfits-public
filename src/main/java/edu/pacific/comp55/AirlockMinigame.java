package edu.pacific.comp55;

import java.awt.event.MouseEvent;
import java.util.ArrayList;

import acm.graphics.GObject;

public class AirlockMinigame extends MinigameClass {
    public static final double WIDTH = 400;
    public static final double HEIGHT = 200;

    private ArrayList<CenteredGRect> buttons;

    public AirlockMinigame(Main program) {
        super(program, WIDTH, HEIGHT);

        buttons = new ArrayList<CenteredGRect>();

        createButtons();
    }

    private void createButtons() {
        CenteredGRect left= new CenteredGRect(50, 50);
        CenteredGRect down = new CenteredGRect(50, 30);
        CenteredGRect up = new CenteredGRect(50, 30);
        CenteredGRect right = new CenteredGRect(50, 50);

        double x = super.container.getX();

        left.setLocation(x + WIDTH*1/4, Main.CENTER_Y);
        down.setLocation(x + WIDTH*2/4, Main.CENTER_Y + 30);
        up.setLocation(x + WIDTH*2/4, Main.CENTER_Y - 30);
        right.setLocation(x + WIDTH*3/4, Main.CENTER_Y);

        push(left);
        buttons.add(left);
        push(down);
        buttons.add(down);
        push(up);
        buttons.add(up);
        push(right);
        buttons.add(right);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        CenteredGRect clicked = getButtonAt(e);

        if (clicked == null) {
            return;
        }

        clicked.setFilled(true);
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
