package minigame.controller;

import minigame.model.GameTable;
import minigame.model.Score;
import minigame.model.Time;
import minigame.view.ViewGame;
import minigame.view.ViewPause;
import minigame.view.DialogWindows.GameOver;
import minigame.view.DialogWindows.MiniTutorial;

/**
 * @author maric
 *
 */
public interface Controller {

	/**
	 * 
	 * @return Minitutorial
	 */
	MiniTutorial createMiniTutorial();

	/**
	 * 
	 * @return View GameOver
	 */
	GameOver createViewGameOver();

	/**
	 * 
	 * @return View Pause
	 */
	ViewPause createViewPause();

	/**
	 * 
	 * @return View Game
	 */
	ViewGame createViewGame();

	/**
	 * 
	 */
	void closeGame();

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
	void endGame();

	/**
	 * 
	 */
	void resumeGame();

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

}
