package minigame.main;

import minigame.controller.ControllerMini;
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
    void startGame();

    /**
	 * 
	 * @return Controller MiniGame
	 */
	static ControllerMini getControllerMiniGame() {
		return ControllerMiniGame.getInstance();
	}

	/**
	 * 
	 * @return true if minigame is over
	 */
	boolean isOver();
}
