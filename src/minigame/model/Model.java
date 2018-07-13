package minigame.model;

import java.util.Map;

import org.apache.commons.lang3.Pair;

import minigame.view.component.GameButton;

/**
 * 
 * @author maric
 *
 */
public interface Model {

    /**
     * 
     * @return  map 
     */
    Map<GameButton, Pair<Integer, Integer>> getCoord();

    /**
<<<<<<< HEAD
     * 
     */
    void up();

    /**
=======
>>>>>>> minigame
     * Movement of the game.
     */
    void moveDown();

    /**
     * 
     * @return row
     */
    int getRow();

    /**
     * 
     * @return col
     */
    int getCol();
<<<<<<< HEAD
=======
    
	/**
	 *
	 */
	int sizeCoordRow();

	/**
	*
	*/
	int sizeCoordCol();

	/**
	 *@param coord 
	 *@return gamebutton
	 */
	GameButton getGameButton(Pair<Integer, Integer> coord);

	/**
	 * 
	 * @param row
	 * @return GameButton
	 */
	List<GameButton> getListGameButton(int row);

	/**
	 * 
	 * @return row
	 */
	int getInitialRow();

	/**
	 * 
	 * @param row
	 * @return
	 */
	boolean isValStart(int row);

	/**
	 * 
	 * @return
	 */
	int getScore();

	/**
	 * 
	 */
	void setScore();
>>>>>>> minigame

}
