package minigame.model;

/**
 * 
 * @author maric
 *
 */
public interface FactoryModel {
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
	 * @return GameTable
	 */
	GameTable createGameTable();
	
	/**
	 * 
	 * @return Score
	 */
	Score createScore();
	
	/**
	 * 
	 * @param sec 
	 * @return Time 
	 */
	Time createTime(Integer sec);
}
