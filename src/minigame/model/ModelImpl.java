package minigame.model;

import java.util.HashMap;
import java.util.Map;
<<<<<<< HEAD

=======
import java.util.stream.Collectors;
>>>>>>> minigame
import org.apache.commons.lang3.Pair;

import minigame.view.component.GameButton;

/**
 * 
 * @author maric
 *
 */
public class ModelImpl implements Model {
<<<<<<< HEAD
    /**
     * 
     */
    private final int row = 5;

    /**
     * 
     */
    private final int col = 4;

    private Map<GameButton, Pair<Integer, Integer>> coord = new HashMap<>();
=======
	/**
	 * 
	 */
	private final int row = 5;

	/**
	 * 
	 */
	private final int col = 4;

	private static final int INC = 5;

	private Map<GameButton, Pair<Integer, Integer>> coord = new HashMap<>();
	private int score;
	
	/**
	 * 
	 * @param scoreStart
	 */
	public ModelImpl(final int scoreStart) {
		score = scoreStart;
	}
>>>>>>> minigame

    @Override
    public final Map<GameButton, Pair<Integer, Integer>> getCoord() {
        return this.coord;
    }
<<<<<<< HEAD

    @Override
    public void up() {

    }

    /**
     * 
     */
    @Override
    public int getRow() {
        return row;
    }
    /**
     * 
     */
    @Override
    public int getCol() {
        return col;
    }

    @Override
    public void moveDown() {
    }
=======
	/**
	 * 
	 */
	@Override
	public int getInitialRow() {
		return row - 2;
	}

	/**
	 * 
	 */
	@Override
	public int getRow() {
		return row;
	}

	/**
	 * 
	 */
	@Override
	public int getCol() {
		return col;
	}

	/**
	 * 
	 */
	@Override
	public void moveDown() {
		this.coord.entrySet().forEach(e -> {
			int riga = this.coord.get(e.getKey()).left;
			riga++;
			Pair<Integer, Integer> p = Pair.of(riga >= row ? 0 : riga, e.getValue().right);
			this.coord.compute(e.getKey(), (k, v) -> p);
		});
	}

	/**
	 * 
	 */
	@Override
	public final int sizeCoordRow() {
		return this.coord.values().size() / col;
	}

	/**
	 * 
	 */
	@Override
	public final int sizeCoordCol() {
		return this.coord.values().size() / row;
	}

	/**
	 * 
	 */
	@Override
	public final GameButton getGameButton(final Pair<Integer, Integer> coord) {
		return this.coord.entrySet().stream().filter(e -> e.getValue().equals(coord)).map(Map.Entry::getKey).findFirst()
				.get();
	}

	/**
	 * 
	 */
	@Override
	public final List<GameButton> getListGameButton(final int row) {
		return this.coord.entrySet().stream().filter(e -> e.getValue().left == row).map(Map.Entry::getKey)
				.collect(Collectors.toList());
	}

	/**
	 * 
	 */
	@Override
	public boolean isValStart(final int rowStart) {
		return rowStart == this.getInitialRow();
	}

	/**
	 * 
	 */
	@Override
	public int getScore() {
		return score;
	}

	/**
	 * 
	 */
	@Override
	public void setScore() {
		this.score += INC;
	}

>>>>>>> minigame
}
