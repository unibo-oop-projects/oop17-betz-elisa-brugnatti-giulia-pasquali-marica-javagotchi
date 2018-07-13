package minigame.controller;

import org.apache.commons.lang3.Pair;

import minigame.model.GameState;
import minigame.model.Model;
import minigame.model.Time;
import minigame.view.ViewGame;
import minigame.view.ViewPause;
import minigame.view.DialogWindows.GameOver;
import minigame.view.DialogWindows.MiniTutorial;
import minigame.view.component.GameButton;

/**
 * @author maric
 *
 */
public interface Controller {

<<<<<<< HEAD
    /**
     * 
     * @return Game's score
     */
    int getscore();

    /**
     * 
     * @param button 
     * @param coord 
     */
    void addCoord(GameButton button, Pair<Integer, Integer> coord);

    /**
     * 
     * @return model
     */
    Model getModel();

    /**
     * 
     * @return Minitutorial
     */
    MiniTutorial createMiniTutorial();

    /**
     * 
     * @return View Game
     */
    ViewGame createViewGame();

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
     * @param gamestate
     *            actual state of game
     */
    void setGameState(GameState gamestate);

    /**
     * 
     * @return state of game
     */
    GameState getGameState();

    /**
     * 
     * @param seconds
     *            time
     */
    void setTimeLabel(int seconds);

    /**
     * 
     * @return time
     */
    Time getTime();

    /**
     * 
     * @param time 
     */
    void setTime(Time time);

    /**
     * 
     * @return time start
     */
    int getTimeStart();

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

=======
	/**
	 * 
	 * @param button
	 * @param coord
	 */
	void addCoord(GameButton button, Pair<Integer, Integer> coord);

	/**
	 * 
	 * @return model
	 */
	Model getModel();

	/**
	 * 
	 * @return Minitutorial
	 */
	MiniTutorial createMiniTutorial();

	/**
	 * 
	 * @return View Game
	 */
	ViewGame createViewGame();

	/**
	 * 
	 * @return actual Game
	 */
	ViewGame getGame();

	/**
	 * 
	 */
	void closeGame();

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
	 * @param gamestate
	 *            actual state of game
	 */
	void setGameState(GameState gamestate);

	/**
	 * 
	 * @return state of game
	 */
	GameState getGameState();

	/**
	 * 
	 * @param seconds
	 *            time
	 */
	void setTimeLabel(int seconds);

	/**
	 * 
	 * @return time
	 */
	Time getTime();

	/**
	 * 
	 * @param time
	 */
	void setTime(Time time);

	/**
	 * 
	 * @return time start
	 */
	int getTimeStart();

	/**
	 * 
	 * @return score
	 */
	int getScore();

	/**
	 * 
	 * @param score
	 */
	void setScore();

	/**
	 * 
	 * @return initial score
	 */
	int getScoreStart();

	/**
	 * 
	 * @return if game is started
	 */
	boolean isGameStart();

	/**
	 * 
	 * @return timelab
	 */
	String getTimelab();

	/**
	 * 
	 * @return scorelab
	 */
	String getScorelab();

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
>>>>>>> minigame
}
