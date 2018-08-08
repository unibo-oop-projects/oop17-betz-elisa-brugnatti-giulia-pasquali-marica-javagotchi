package minigame.controller;

import minigame.audio.Music;
import minigame.view.FactoryView;
import minigame.view.component.FactoryComponent;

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
	FactoryComponent getFactoryComponent();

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
