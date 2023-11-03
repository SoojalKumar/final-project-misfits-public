package edu.pacific.comp55;
import acm.graphics.GLabel;
import acm.graphics.GObject;
import acm.graphics.GPoint;
import acm.graphics.GRect;
import java.awt.event.MouseEvent;

public class StartMenu extends MenuClass {

    public StartMenu(MainClass program) {
        super(program);

        GLabel hi = new GLabel("Hello there", 10, 10);
        this.push(hi);

        GRect startButton = new GRect(program.CENTER_X, program.CENTER_Y, 100, 100);
        this.push(startButton);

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
