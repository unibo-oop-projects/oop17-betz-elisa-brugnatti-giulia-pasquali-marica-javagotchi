package minigame.model;
/**
 * 
 * @author maric
 *
 */
public interface Time extends java.io.Serializable {

	/**
	 * Beginning of the actual game.
	 */
	void start();

	/**
	 * 
	 * @return seconds passed
	 */
	int getSeconds();

	/**
	 * 
	 */
	void stopTimer();

	/**
	 * 
	 * @return Time
	 */

	Time restart();

	/**
	 * 
	 * @return time start
	 */
	int getTimeStart();
	
	/**
	 * 
	 * @return
	 */
	boolean isTimeGame();
	
	/**
	 * 
	 * @return
	 */
	boolean isTimeStart();
	
	/**
	 * 
	 */
	void addTime();

	/**
	 * 
	 * @return
	 */
	boolean isTimeToAddTime();

}

