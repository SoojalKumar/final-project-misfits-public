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
    private Main program;


    MenuManager(Main program) {
        this.program = program;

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
        program.removeStatusBar(); // Ensure the status bars are removed when the start menu is shown
    }

    public void loadGame() {
        gameplayMenu.load();
        currentMenu = gameplayMenu;
        program.addStatusBar(); // This will add the status bars to the gameplay menu
    }

    public void loadMinigame(ShipSystems system) {
        previousMenu = currentMenu;
        switch (system) {
            case AIRLOCK:
            	if (ReactorMinigame.airlockPower >= 1) {
            		airlock.load();
                    currentMenu = airlock;
            	} else {
            		System.out.println("Airlock has no power");
            	}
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
            	if (ReactorMinigame.weaponPower >= 1) {
            		minigun.load();
                    currentMenu = minigun;
            	} else {
            		System.out.println("Weapons has no power");
            	}
                break;
            case OXYGEN:
            	if (ReactorMinigame.oxygenPower >= 1) {
            		oxygen.load();
                    currentMenu = oxygen;
            	} else {
            		System.out.println("Oxygen has no power");
            	}
                break;
            case RADAR:
            	if (ReactorMinigame.radarPower >= 1) {
            		sonar.load();
                    currentMenu = sonar;
            	} else {
            		System.out.println("Radar has no power");
            	}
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
