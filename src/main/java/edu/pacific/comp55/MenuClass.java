package edu.pacific.comp55;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import acm.graphics.GObject;
import acm.graphics.GPoint;

// Abstract class instead of interface since some functions are pre-defined,
// while some other functions (MousePressed) are abstract and to be implemented
// by classes extending MenuClass
public abstract class MenuClass {

    protected ArrayList<GObject> UIElements;
    private Main program;

    /**
     * Reference to graphics program required for adding and removing GObjects
     * to the screen
     * @param program
     */
    public MenuClass(Main program) {
        this.program = program;
        UIElements = new ArrayList<GObject> ();
    }

    public void load() {
        for (GObject element : UIElements) {
            program.add(element);
        }
    }

    public void unload() {
        for (GObject element : UIElements) {
            program.remove(element);
        }
        // We use removeAll. Removing elements individually in a for loop will
        // cause an java.util.ConcurrentModificationException error. This is
        // because the for loop is already looking at the array, hence we cannot
        // remove elements from it. Luckily removeAll() is a function for
        // ArrayLists.
        UIElements.removeAll(UIElements);
    }

    public void push(GObject object) {
        UIElements.add(object);
    }

    public void pop(GObject object) {
        UIElements.remove(object);
    }

    public abstract void mousePressed(MouseEvent e);

    public GObject getUIElementAt(GPoint location) {
        GObject clickedOn = null;
        
        // Checks objects in the the menu and compare it to the location of the
        // mouse event for collisions 
        for (GObject obj : UIElements) {
            if (obj.contains(location)) {
                if (clickedOn != null) {
                    // If there are more than one objects in the same position,
                    // unexpected behavior may occur
                    System.out.println("More than one object at position!");
                }
                clickedOn = obj;
            }
        }

        if (clickedOn != null) {
            System.out.println("Clicked on " + clickedOn);
        }

        return clickedOn;
    }

    public GObject getUIElementAt(MouseEvent e) {
        double x = e.getX();
        double y = e.getY();
        return getUIElementAt(new GPoint(x, y));
    }

}
