package minigame.model;

/**
 * 
 * @author maric
 *
 */
public interface Score {

	/**
	 * 
	 * @return score
	 */
	int getScore();

	/**
	 * 
	 */
	void setScore();
	
	/**
	 * @return string score
	 */
	String textScore();

	/**
	 * 
	 * @return best score
	 */
	int getBestScore();
	
	/**
	 * 
	 * @return string best score
	 */
	String textBestScore();
}
