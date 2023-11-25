package edu.pacific.comp55;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class MenuManager {

    public MenuClass currentMenu;
    private MenuClass previousMenu;
    private StartMenu startMenu;
    private GameplayMenu gameplayMenu;
    private ReactorMinigame reactorMini;

    MenuManager(Main program) {
        // Initialize menus
        startMenu = new StartMenu(program);
        gameplayMenu = new GameplayMenu(program);

        // Initialize minigames
        reactorMini = new ReactorMinigame(program);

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

    public void loadReactor() {
        previousMenu = currentMenu;
        reactorMini.load();
        currentMenu = reactorMini;
    }

    public void unloadReactor() {
        reactorMini.unload();
        currentMenu = previousMenu;
    }

    public void toggleReactor() {
        if (currentMenu == reactorMini) {
            unloadReactor();
        } else {
            loadReactor();
        }
    }

    public void mousePressed(MouseEvent e) {
        currentMenu.mousePressed(e);
    }

    public void mouseDragged(MouseEvent e) {
        currentMenu.mouseDragged(e);
    }

    public void mouseReleased(MouseEvent e) {
        currentMenu.mouseReleased(e);
    }

    public void keyPressed(KeyEvent e) {
        currentMenu.keyPressed(e);

        switch (e.getKeyCode()) {
            case KeyEvent.VK_E:
                currentMenu.interact();
                break;
        }
    }

    public void update() {
        currentMenu.update();

        // Continue updating the game if the current menu is a Minigame
        if (currentMenu instanceof MinigameClass) {
            gameplayMenu.update();
        }
    }
}
