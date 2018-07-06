package minigame.view.component;

import java.awt.Color;
import javax.swing.JButton;

import org.apache.commons.lang3.Pair;

/**
 * 
 * @author maric
 *
 */
public class GameButton extends JButton {

    /**
     * 
     */
    private static final long serialVersionUID = 5145531697585249604L;

    private Pair<Integer, Integer> coord;

    /**
     * 
     * @param i
     *            row
     * @param j
     *            column
     */
    public GameButton(final int i, final int j) {
        this.setBackground(Color.WHITE);
        this.coord = Pair.of(i, j);
    }

    /**
     * 
     * @return Button's coordinates
     */
    public Pair<Integer, Integer> getCoord() {
        return this.coord;
    }

    /**
     * 
     * @param coord 
     */
    public void setCoord(final Pair<Integer, Integer> coord) {
        this.coord = coord;
    }


}
