package edu.pacific.comp55;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class MenuManager {

    private Main program;
    private MenuClass currentMenu;
    private StartMenu startMenu;
    private GameplayMenu gameplayMenu;

    MenuManager(Main program) {
        // Keep a reference to the graphics program so that we can add/remove
        // elements.
        this.program = program;

        // Initialize menus
        startMenu = new StartMenu(program);
        gameplayMenu = new GameplayMenu(program);

        startMenu.load();
        currentMenu = startMenu;
    }

    public void loadTitle() {
        currentMenu.unload();
        startMenu.load();
        currentMenu = startMenu;
    }

    public void loadGame() {
        currentMenu.unload();
        gameplayMenu.load();
        currentMenu = gameplayMenu;
    }

    public void mousePressed(MouseEvent e) {
        currentMenu.mousePressed(e);
    }

    public void mouseDragged(MouseEvent e) {
        currentMenu.mouseDragged(e);
    }

    public void keyPressed(KeyEvent e) {
        currentMenu.keyPressed(e);
    }
    
    public void update() {
        currentMenu.update();
    }
}
