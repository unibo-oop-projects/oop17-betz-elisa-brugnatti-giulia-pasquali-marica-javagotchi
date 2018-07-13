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
     * 
     */
    void up();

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

}
