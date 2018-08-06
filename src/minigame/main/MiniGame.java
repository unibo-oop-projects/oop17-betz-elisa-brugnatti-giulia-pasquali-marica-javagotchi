package minigame.main;

import javagotchi.model.Javagotchi;
import minigame.controller.FactoryController;
import minigame.controller.FactoryControllerImpl;

/**
 * 
 * @author maric
 *
 */
public interface MiniGame {

	/**
	 * @param java javagotchi chosen 
	 */
	void startGame(Javagotchi java);

	/**
	 * 
	 * @return Controller MiniGame
	 */
	static FactoryController getFactoryController() {
		return new FactoryControllerImpl();
	}
}

