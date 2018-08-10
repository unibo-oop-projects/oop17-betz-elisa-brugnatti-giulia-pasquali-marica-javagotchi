package minigame.controller;

import javagotchi.controller.home.HomeController;
import minigame.controller.file.SavedData;
import minigame.model.Model;
import minigame.view.View;

/**
 * @author maric
 *
 */
public interface ControllerMiniGame {

	/**
	 * 
	 */
	void newGame();

	/**
	 * 
	 */
	void startGame();

	/**
	 * 
	 */
	void playGame();

	/**
	 * 
	 */
	void pauseGame();

	/**
	 * 
	 */
	void resumeGame();

	/**
	 * 
	 */
	void endGame();

	/**
	 * 
	 */
	void resetGame();

	/**
	 * 
	 */
	void saveGame();

	/**
	 * 
	 */
	void continueGame();

	/**
	 * 
	 */
	void backToMenu();

	/**
	 * 
	 */
	void exit();

	/**
	 * 
	 * @return model
	 */
	Model getModel();

	/**
	 * 
	 * @return view
	 */
	View getView();

	/**
	 * 
	 * @return saved data
	 */
	SavedData getSavedData();

	/**
	 * 
	 * @param hc
	 */
	void setHomeController(HomeController hc);

}

