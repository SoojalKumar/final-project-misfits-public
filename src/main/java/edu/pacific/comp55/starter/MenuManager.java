package edu.pacific.comp55.starter;
import java.util.ArrayList;

import acm.graphics.GLabel;
import acm.graphics.GObject;

public class MenuManager {
    /**
     * This class manages menus and UI
     * TODO: Make the menus interfaceable so that minigames can be created in a
     * separate class file.
     */
    private MainClass program;
    private ArrayList<GObject> UIElements;
    private StartMenu startMenu;

    MenuManager(MainClass program) {
        // Keep a reference to the graphics program so that we can add/remove
        // elements.
        this.program = program;

        // Keep track of the elements we are adding so that we can later remove
        // just UI elements not all graphical elements from the program.
        UIElements = new ArrayList<GObject>();

        startMenu = new StartMenu(program);
        startMenu.load();
    }

    public void loadTitle() {
        clearUI();
        GLabel title = new GLabel("Zero-G Survival", 100, 100);
        add(title);
    }

    public void loadGame() {
        clearUI();
        GLabel label = new GLabel("This is gameplay", 100, 100);
        add(label);
    }

    /**
     * Add element to both GraphicsProgram and arraylist.
     * 
     * Ensures that UI elements that are added to the program are tracked and properly referenced.
     * @param obj
     */
    private void add(GObject obj) {
        program.add(obj);
        UIElements.add(obj);
    }

    /**
     * Remove element from both GraphicsProgram and arraylist.
     * 
     * Ensures that UI elements that are added to the program are tracked and properly referenced.
     * @param obj
     */
    private void remove(GObject obj) {
        program.remove(obj);
        UIElements.remove(obj);
    }

    /**
     * Removes all of the UI elements tracked in UIElements to prepare for
     * adding new elements to the screen.
     */
    private void clearUI() {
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
}
