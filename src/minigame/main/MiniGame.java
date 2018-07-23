package minigame.main;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;

/**
 * 
 * @author maric
 *
 */
public interface MiniGame {

	/**
	 * 
	 */
	Controller CONTROLLER = ControllerMiniGame.getInstance();
    /**
     * 
     */
    static void startGame() {
    	CONTROLLER.createViewGame().display();
		CONTROLLER.createMiniTutorial();
    }
}
