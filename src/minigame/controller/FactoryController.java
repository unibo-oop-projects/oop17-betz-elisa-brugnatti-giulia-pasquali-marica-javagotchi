package minigame.controller;

import minigame.audio.Music;
import minigame.view.FactoryView;

/**
 * 
 * @author maric
 *
 */
public interface FactoryController {

	/**
	 * 
	 * @return FactoryComponent
	 */
	FactoryView getFactoryView();

	/**
	 * 
	 * @return Factory ControllerMiniGame
	 */
	ControllerMiniGame getControllerMiniGame();

	/**
	 * 
	 * @return music
	 */
	Music getMusic();
}
