package minigame.model;

import java.util.HashMap;
import java.util.Map;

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
    private final int row = 5;

    /**
     * 
     */
    private final int col = 4;

    private Map<GameButton, Pair<Integer, Integer>> coord = new HashMap<>();

    @Override
    public final Map<GameButton, Pair<Integer, Integer>> getCoord() {
        return this.coord;
    }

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
}
