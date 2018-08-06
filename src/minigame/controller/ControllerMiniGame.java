package minigame.controller;

import minigame.main.MiniGame;
import minigame.model.GameState;
import minigame.model.GameTable;
import minigame.model.Score;
import minigame.model.Time;
import minigame.view.FrameDefault;
import minigame.view.MenuMiniGame;
import minigame.view.ViewGame;

/**
 * @author maric
 *
 */
public interface ControllerMini {
	/**
	 * 
	 * @return minigame 
	 */
	MiniGame getMiniGame();

	/**
	 * 
	 * @param mini
	 */
	void setMiniGame(MiniGame mini);

	/**
	 * 
	 * @return View Game
	 */
	ViewGame getViewGame();

	/**
	 * 
	 */
	void startGame();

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
	void reset();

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
	 * @return game state
	 */
	GameState getGameState();
	
	/**
	 * 
	 * @param state
	 */
	void setGameState(GameState state);

	/**
	 * 
	 */
	void move();

	/**
	 * 
	 * @param sec
	 */
	void updateTimeGui(int sec);

	/**
	 * 
	 * Debugging.
	 * 
	 * @param string
	 *            msg
	 */
	static void log(final String string) {
		System.out.println(string);
	}

	/**
	 * 
	 * @return
	 */
	MenuMiniGame getMenu();
}
