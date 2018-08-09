package minigame.controller;


import javagotchi.controller.home.HomeController;
import minigame.model.Model;
import minigame.utility.Utility;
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
	 * @return true if file SaveGame exist
	 */
	boolean existFileSaveGame();

	/**
	 * 
	 * @return path of file best score
	 */
	static String getFileBestScore() {
		return System.getProperty("user.home") + System.getProperty("file.separator") + "BestScore.txt";
	}
	
	/**
	 * 
	 * @return true if file of best score exist
	 */
	static boolean existFileBestScore() {
		return Utility.existFile(getFileBestScore());
	}

	/**
	 * 
	 * @param hc 
	 */
	void setHomeController(HomeController hc);

}

