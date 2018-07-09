package minigame.model;

import java.util.List;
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
	 * @return map
	 */
	Map<GameButton, Pair<Integer, Integer>> getCoord();

	/**
	 *
	 */
	int sizeCoordRow();

	/**
	*
	*/
	int sizeCoordCol();

	/**
	 *
	 */
	GameButton getGameButton(final Pair<Integer, Integer> coord);

	/**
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
	boolean isValStart(final int row);

}
