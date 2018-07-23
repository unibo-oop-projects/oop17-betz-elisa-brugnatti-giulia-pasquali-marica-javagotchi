package minigame.view.component;

import java.awt.Color;
import javax.swing.JButton;

import org.apache.commons.lang3.Pair;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;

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

    private static final String START = "START!";
    private Pair<Integer, Integer> coord;
    private static final Controller CONTROLLER = ControllerMiniGame.getInstance();

    /**
     * @param p
     *            coord
     */
    public GameButton(final Pair<Integer, Integer> p) {
        this.setBackground(Color.WHITE);
        this.setCoord(p);

        this.addActionListener(e -> {

            final GameButton but = ((GameButton) e.getSource());
            Controller.log("Button: " + but.getCoord() + " -> Color: " + but.getBackground().toString());

            if (CONTROLLER.isRowOfGame(but)) {
                if (but.getText() == START) {
                    CONTROLLER.startGame();
                }
                if (but.getBackground().equals(Color.WHITE)) {
                    CONTROLLER.endGame();
                } else {
                    CONTROLLER.move();
                    CONTROLLER.getModel().setScore();
                    CONTROLLER.createViewGame().setWorld();
                }

            }
        });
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

    /**
     * 
     */
    @Override
    public String toString() {
        return "[" + this.getCoord() + "]";
    }


}
