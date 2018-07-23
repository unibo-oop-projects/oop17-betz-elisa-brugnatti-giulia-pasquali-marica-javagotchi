package minigame.model;

import java.util.List;
import org.apache.commons.lang3.Pair;

/**
 * 
 * @author maric
 *
 */
public interface GameTable {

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
	 * @return list coord
	 */
	List<Pair<Integer, Integer>> getCoords();
	
	/**
	 * 
	 * @param coord
	 *            coord of button
	 */
	void add(Pair<Integer, Integer> coord);

	/**
	 * 
	 * @return true
	 */
	boolean isInitialRow(final int r);

	/**
	 * @return new list of coord
	 */
	List<Pair<Integer, Integer>> move();

}
