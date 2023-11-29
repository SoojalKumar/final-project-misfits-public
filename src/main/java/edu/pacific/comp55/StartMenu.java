package edu.pacific.comp55;
import acm.graphics.GLabel;
import acm.graphics.GObject;
import edu.pacific.comp55.starter.GButton;

import java.awt.Font;
import java.awt.event.MouseEvent;

public class StartMenu extends MenuClass {

    // Constants
    public static final String TITLE = "Zero-G Survival";
    private static final Font TITLE_FONT = new Font("Helvetica", Font.ITALIC, 50);
    private static final Font BUTTON_FONT = new Font("Verdana", Font.PLAIN, 32);
    private static final double BUTTON_WIDTH = 450;
    private static final double BUTTON_HEIGHT = 75;

    private GButton startButton;

    // Testing
    // private StaticImage a = new StaticImage();

    public StartMenu(Main program) {
        super(program);

        createTitle();
        createStartButton();
        // push(a);
    }

    @Override
    public void update() {
        for (int i = 0; i < 10000; i++) {
            // a.update();
        }
    }

    private void createStartButton() {
        // GRect button = new GRect(BUTTON_WIDTH, BUTTON_HEIGHT);
        // button.setLocation(Main.CENTER_X - BUTTON_WIDTH / 2, Main.CENTER_Y);
        double x = Main.CENTER_X - BUTTON_WIDTH / 2;
        double y = Main.CENTER_Y;

        // Thank you professor for the GButton class for us to use
        GButton button = new GButton("Start", x, y, BUTTON_WIDTH, BUTTON_HEIGHT);
        button.setFont(BUTTON_FONT);

        push(button);
        this.startButton = button;
    }

    private void createTitle() {
        GLabel title = new GLabel(TITLE);
        title.setFont(TITLE_FONT);

        // Calculate the position so that it is centered horizontally and
        // located towards the top of the window
        double xOffset = title.getWidth() / 2;
        title.setLocation(Main.CENTER_X - xOffset, Main.CENTER_Y / 3);
        this.push(title);
    }

    @Override
	public void mousePressed(MouseEvent e) {
        GObject clickedOn = getUIElementAt(e);
        
        if (clickedOn == startButton) {
            this.unload();
            this.program.menuManager.loadGame();
        }
	}
}
