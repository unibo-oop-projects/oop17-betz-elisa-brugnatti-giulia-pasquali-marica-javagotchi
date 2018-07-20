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
public class ModelImpl implements Model {

    /**
     * 
     */
    private static final int INC = 5;
    private static final int ROW = 5;
    private static final int COL = 4;
    private static final int SCORE_INITIAL = 0;
    private int score = 0;
    private List<Pair<Integer, Integer>> coords = new ArrayList<>();

    public ModelImpl() {
        score = SCORE_INITIAL;
    }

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

    /**
     * 
     */
    @Override
    public int getScoreStart() {
        return SCORE_INITIAL;
    }

    /**
     * 
     */
    @Override
    public void move() {
        for (int i = 0; i < this.coords.size(); i++) {
            int riga = this.coords.get(i).left;
            int colonna = this.coords.get(i).right;
            riga++;
            this.coords.remove(i);
            this.coords.add(i, Pair.of(riga >= ROW ? 0 : riga, colonna));
        }
    }

    /**
     * 
     */
    @Override
    public List<Pair<Integer, Integer>> getCoords() {
        return coords;
    }
}
