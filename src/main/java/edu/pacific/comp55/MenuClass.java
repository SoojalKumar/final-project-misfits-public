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
    private int count = 0;
    private boolean isLoaded = false;
    private boolean rayReady = true;

    // Placeholder events to be overridden
    public void mousePressed(MouseEvent e) { };
    public void mouseDragged(MouseEvent e) { };
    public void mouseReleased(MouseEvent e) { };
    public void mouseClicked(MouseEvent e) { };
    public void keyPressed(KeyEvent e) { };
    public void update() { };
    public void interact() { };
    
    public Main getMainProgram() {
        return program;
    }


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
            // Add elements to the program if not added already
            if (!isLoaded) {
                program.add(element);
                count++;
            }
            element.setVisible(true);
        }
        isLoaded = true;
    }

    public void unload() {
        for (GObject element : UIElements) {
            // Simply hide elements to allow toggling them on again
            element.setVisible(false);
        }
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
     * Instantly push and load singular object into menu
     * @param object
     */
    public void add(GObject object) {
        push(object);
        program.add(object);

        // If the currently loaded menu is not this, ensure that newly added
        // objects are sent backwards enough layers to be below the currently
        // loaded menu
        MenuClass curr = program.menuManager.currentMenu;
        if (curr != this) {
            int layers = curr.getElementCount();
            for (int i = 0; i < layers; i++) {
                object.sendBackward();
            }
        }
    }

    /**
     * Instantly pop and remove singular object in menu
     * @param object
     */
    public void remove(GObject object) {
        pop(object);
        program.remove(object);
        count--;
    }

    /**
     * Instantly pop and remove all objects in menu
     * Differs from unload() as that function only hides elements
     * @param object
     */
    public void removeAll() {
        for (GObject UIElement : UIElements) {
            program.remove(UIElement);
        }

        UIElements.removeAll(UIElements);
        count = 0;
    }

    /**
     * Remove a GObject to the menu's array of UI elements
     * Remember to remove objects beforehand with remove() if needed
     * @param object
     */
    public void pop(GObject object) {
        UIElements.remove(object);
    }

    public GObject getUIElementAt(GPoint location) {
        GObject clickedOn = null;
        
        // Checks objects in the the menu and compare it to the location of the
        // mouse event for collisions 
        for (GObject obj : UIElements) {
            if (obj.contains(location)) {
                if (clickedOn != null) {
                    // If there are more than one objects in the same position,
                    // unexpected behavior may occur
                    // System.out.println("More than one object at position!");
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

    public int getElementCount() {
        return UIElements.size();
    }

    public int getLoadedElementCount() {
        return this.count;
    }
    
    public boolean isRayReady() {
    	System.out.println("returning ray value of " + rayReady);
    	return rayReady;
    }
    
    public void setRayReady(boolean value) {
    	this.rayReady = value;
    	System.out.println("Ray value is set to " + rayReady);
    }
}
