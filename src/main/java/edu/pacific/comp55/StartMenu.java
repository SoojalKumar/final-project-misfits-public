package edu.pacific.comp55;
import acm.graphics.GLabel;
import acm.graphics.GObject;
import acm.graphics.GPoint;
import acm.graphics.GRect;

import java.awt.Font;
import java.awt.event.MouseEvent;

public class StartMenu extends MenuClass {

    public static final String TITLE = "Zero-G Survival";
    public static final Font TITLE_FONT = new Font("Helvetica", Font.ITALIC, 50);

    // Objects
    private GLabel titleObject;

    public StartMenu(Main program) {
        super(program);

        createTitle();

        GRect startButton = new GRect(Main.CENTER_X, Main.CENTER_Y, 100, 100);
        this.push(startButton);

    }

    private void createTitle() {
        GLabel title = new GLabel(TITLE);
        title.setFont(TITLE_FONT);

        // Calculate the position so that it is centered horizontally and
        // located towards the top of the window
        double xOffset = title.getWidth() / 2;
        title.setLocation(Main.CENTER_X - xOffset, Main.CENTER_Y / 3);
        this.push(title);

        this.titleObject = title;
    }

    @Override
	public void mousePressed(MouseEvent e) {
        GObject clicked = null;
        GPoint mousePos = new GPoint(e.getX(), e.getY());
        
        // Checks objects in the the menu and compare it to the location of the
        // mouse event for collisions 
        for (GObject obj : UIElements) {
            if (obj.contains(mousePos)) {
                clicked = obj;
                break;
            }
        }

        if (clicked != null) {
            System.out.println("Clicked on " + clicked);
        }
	}
}
