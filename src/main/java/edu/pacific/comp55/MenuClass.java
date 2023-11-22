package edu.pacific.comp55;
import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import acm.graphics.GObject;
import acm.graphics.GPoint;

// Abstract class instead of interface since some functions are pre-defined,
// while some other functions (MousePressed) are abstract and to be implemented
// by classes extending MenuClass
public abstract class MenuClass {

    protected ArrayList<GObject> UIElements;
    protected Main program;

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

    /**
     * Add a GObject to the menu's array of UI elements
     * Remember to load objects with load()
     * @param object
     */
    public void push(GObject object) {
        UIElements.add(object);
    }

    /**
     * Remove a GObject to the menu's array of UI elements
     * Remember to remove objects beforehand with remove() if needed
     * @param object
     */
    public void pop(GObject object) {
        UIElements.remove(object);
    }

    /**
     * Remove a GObject from the screen
     * Does not remove object from internal list. Use pop() instead
     * @param object
     */
    public void remove(GObject object) {
        program.remove(object);
    }


    /**
     * Require classes that inherit this class to implement mouse handling
     * @param e
     */
    public abstract void mousePressed(MouseEvent e);

    /**
     * Require classes that inherit this class to implement key handling
     * @param e
     */
    public abstract void keyPressed(KeyEvent e);

    /**
     * Require classes that inherit this class to implement update handling
     * @param e
     */
    public abstract void update();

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
