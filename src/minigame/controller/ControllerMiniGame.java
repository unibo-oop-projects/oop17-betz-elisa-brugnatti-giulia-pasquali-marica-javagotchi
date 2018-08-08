package minigame.controller;

import javagotchi.model.Javagotchi;
import minigame.model.FactoryModel.GameState;
import minigame.model.GameTable;
import minigame.model.Score;
import minigame.model.Time;
import minigame.view.MenuMiniGame;
import minigame.view.ViewMiniGame;

/**
 * @author maric
 *
 */
public interface ControllerMiniGame {

	/**
	 * 
	 * @return javagotchi chosen
	 */
	Javagotchi getGotchi();

	/**
	 * 
	 * @param java
	 *            javagotchi chosen
	 */
	void setGotchi(Javagotchi java);
	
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
	 * @return MENU
	 */
	MenuMiniGame getMenu();

	/**
	 * 
	 * @return View Game
	 */
	ViewMiniGame getViewMiniGame();
	
	/**
	 * 
	 * @return path of file Best Score
	 */
	String getFileBestScore();

	/**
	 * 
	 * @return true if file SaveGame exist
	 */
	boolean existFileSaveGame();

	/**
	 * 
	 * @return true if file BestScore exist
	 */
	boolean existFileBestScore();
	
	/**
	 * 
	 * @return model
	 */
	GameTable getGameTable();

	/**
	 * 
	 * @return time
	 */
	Time getTime();

	/**
	 * @return score
	 */
	Score getScore();

	/**
	 * 
	 * @param state
	 */
	void setGameState(GameState state);

	/**
	 * 
	 * @param state
	 * @return true
	 */
	boolean isGameState(GameState state);

	/**
	 * 
	 * @param sec
	 */
	void updateTimeGui(int sec);

}

