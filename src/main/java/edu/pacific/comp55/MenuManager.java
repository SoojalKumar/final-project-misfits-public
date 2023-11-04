package edu.pacific.comp55;
import java.util.ArrayList;

import acm.graphics.GLabel;
import acm.graphics.GObject;

public class MenuManager {

    private Main program;
    private StartMenu startMenu;
    private GameplayMenu gameplayMenu;

    MenuManager(Main program) {
        // Keep a reference to the graphics program so that we can add/remove
        // elements.
        this.program = program;

        // Initialize menus
        startMenu = new StartMenu(program);
        gameplayMenu = new GameplayMenu(program);
    }

    public MenuClass loadTitle() {
        startMenu.load();
        return startMenu;
    }

    public void loadGame() {
        // clearUI();
        gameplayMenu.load();
        program.beginGame();
    }
}
