package minigame.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.Pair;

import minigame.view.component.GameButton;

/**
 * 
 * @author maric
 *
 */
public class GameTableImpl implements GameTable {
	/**
	 * 
	 */
	private static final int ROW = 5;
	private static final int COL = 4;
	private final List<Pair<Integer, Integer>> coords = new ArrayList<>();


    /**
     * 
     */
    @Override
    public int getRow() {
        return ROW;
    }

    /**
     * 
     */
    @Override
    public int getCol() {
        return COL;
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
			int colonna = this.coords.get(i).right;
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
	public boolean isInitialRow(final int r) {
		return r == ROW - 2;
	}

}
