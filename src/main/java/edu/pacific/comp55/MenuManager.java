package edu.pacific.comp55;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import org.checkerframework.checker.units.qual.s;

public class MenuManager {

    public MenuClass currentMenu;
    private MenuClass previousMenu;
    private StartMenu startMenu;
    private GameplayMenu gameplayMenu;
    private ReactorMinigame reactor;
    private AirlockMinigame airlock;
    private MiniGun minigun;
    private OxygenMinigame oxygen;
    private SonarMinigame sonar;

    MenuManager(Main program) {
        // Initialize menus
        startMenu = new StartMenu(program);
        gameplayMenu = new GameplayMenu(program);

        // Initialize minigames
        reactor = new ReactorMinigame(program);
        airlock = new AirlockMinigame(program);
        minigun = new MiniGun(program);
        oxygen = new OxygenMinigame(program);
        sonar = new SonarMinigame(program);

        startMenu.load();
        currentMenu = startMenu;
    }

    /**
     * Used for layer control since loading a minigame adds objects, but unloading minigames 
     */
    public int getMinigameObjectCount() {
        int count = 0;
        count += reactor.getLoadedElementCount();
        count += airlock.getLoadedElementCount();
        count += minigun.getLoadedElementCount();
        count += oxygen.getLoadedElementCount();
        count += sonar.getLoadedElementCount();
        return count;
    }

    public void loadTitle() {
        currentMenu.unload();
        startMenu.load();
        currentMenu = startMenu;
    }

    public void loadGame() {
        currentMenu.removeAll();
        gameplayMenu.load();
        currentMenu = gameplayMenu;
    }

    public void loadMinigame(ShipSystems system) {
        previousMenu = currentMenu;
        switch (system) {
            case AIRLOCK:
                airlock.load();
                currentMenu = airlock;
                break;
            case ENGINE:
                // Placeholder
                airlock.load();
                currentMenu = airlock;
                break;
            case HELM:
                // Placeholder
                airlock.load();
                currentMenu = airlock;
                break;
            case MINIGUN:
                minigun.load();
                currentMenu = minigun;
                break;
            case OXYGEN:
                oxygen.load();
                currentMenu = oxygen;
                break;
            case RADAR:
                sonar.load();
                currentMenu = sonar;
                break;
            case REACTOR:
                reactor.load();
                currentMenu = reactor;
                break;
        }
    }

    public void unloadMinigame() {
        currentMenu.unload();
        currentMenu = previousMenu;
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
        // Continue updating the game if the current menu is a Minigame
        if (currentMenu instanceof MinigameClass) {
            gameplayMenu.update();
        }

        currentMenu.update();
    }
}
