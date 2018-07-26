package minigame.model;

/**
 * 
 * @author maric
 *
 */
public interface FactoryModel {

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
	 * @return Time
	 */
	Time createTime();
}
