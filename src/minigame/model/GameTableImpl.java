package minigame.model;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.Pair;

/**
 * 
 * @author maric
 *
 */
public class GameTableImpl implements GameTable {

	/**
	 * 
	 */
	private static final int ROW = 5; // almeno 3
	private static final int COL = 4; // almeno 2
	private final List<Pair<Integer, Integer>> coords = new ArrayList<>();

	/**
	 * 
	 */
	@Override
	public Pair<Integer, Integer> getDimensionGame() {
		return Pair.of(ROW, COL);
	}

	/**
	 * 
	 */
	@Override
	public List<Pair<Integer, Integer>> getCoords() {
		return this.coords;
	}

	/**
	 * 
	 * @param p
	 */
	@Override
	public void add(final Pair<Integer, Integer> p) {
		this.coords.add(p);
	}

	/**
	 * 
	 */
	@Override
	public List<Pair<Integer, Integer>> move() {
		for (int i = 0; i < this.coords.size(); i++) {
			int riga = this.coords.get(i).left;
			final int colonna = this.coords.get(i).right;
			riga++;
			this.coords.remove(i);
			this.coords.add(i, Pair.of(riga >= ROW ? 0 : riga, colonna));
		}
		return this.coords;
	}

	/**
	 * 
	 */
	@Override
	public int getInitialRow() {
		return ROW - 2;
	}

	/**
	 * 
	 */
	@Override
	public boolean isValStart(final int rowStart) {
		return rowStart == this.getInitialRow();
	}

}
