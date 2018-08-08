package minigame.model;

import javagotchi.model.Javagotchi;

/**
 * 
 * @author maric
 *
 */
public interface Model {

	/**
	 * 
	 * @author maric
	 *
	 */
	enum GameState {
		NULL, STARTED, OVER, PAUSE;
	}
	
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
	 * @return gameTable
	 */
	GameTable getGameTable();

	/**
	 * 
	 * @return time
	 */
	Time getTime();

	/**
	 * 
	 * @return score
	 */
	Score getScore();

	/**
	 * 
	 * @param gameTable
	 */
	void setGameTable(GameTable gameTable);

	/**
	 * 
	 * @param time
	 */
	void setTime(Time time);

	/**
	 * 
	 * @param score
	 */
	void setScore(Score score) ;
	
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
	 */
	void initModel();
}
