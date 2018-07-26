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
	 * @return Dimension of MiniGame 
	 */
	Pair<Integer, Integer> getDimensionGamew();
	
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
	 * @return row
	 */
	int getInitialRow();

	/**
	 * 
	 * @param row selected
	 * @return true if row is initial val
	 */
	boolean isValStart(int row);

	/**
	 * @return new list of coord
	 */
	List<Pair<Integer, Integer>> move();

}
