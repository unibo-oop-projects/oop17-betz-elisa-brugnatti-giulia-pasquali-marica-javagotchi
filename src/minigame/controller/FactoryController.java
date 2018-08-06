package minigame.controller;

import minigame.audio.Music;
import minigame.model.FactoryModel;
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
	 * @return FactoryModel
	 */
	FactoryModel getFactoryModel();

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
