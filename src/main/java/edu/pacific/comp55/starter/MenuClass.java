package edu.pacific.comp55.starter;
import java.util.ArrayList;
import acm.graphics.GObject;

public class MenuClass {

    private ArrayList<GObject> UIElements;
    private MainClass program;

    /**
     * Reference to graphics program required for adding and removing GObjects
     * to the screen
     * @param program
     */
    public MenuClass(MainClass program) {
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
}
