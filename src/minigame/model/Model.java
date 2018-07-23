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
     * @return row
     */
    int getInitialRow();

    /**
     * 
     * @param row 
     * @return true if row is initial val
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

    /**
     * 
     * @return initial score
     */
    int getScoreStart();

    /**
     * 
     */
    void move();

    /**
     * 
     * @return list coord
     */
    List<Pair<Integer, Integer>> getCoords();

}
