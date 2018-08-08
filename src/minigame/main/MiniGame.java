package minigame.main;

import minigame.controller.FactoryController;
import minigame.controller.FactoryControllerImpl;

/**
 * 
 * @author maric
 *
 */
public interface MiniGame extends Runnable {

	/**
	 * 
	 * @return Controller MiniGame
	 */
	static FactoryController getFactoryController() {
		return new FactoryControllerImpl();
	}
}

