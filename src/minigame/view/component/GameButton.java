package minigame.view.component;

import java.awt.Color;
import javax.swing.JButton;

import org.apache.commons.lang3.Pair;

import minigame.controller.Controller;
import minigame.main.MiniGame;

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

	private static final String VOID_LAB = " ";
	private static final String START_LAB = "START!";
	private static final String TIME_LAB = "TIME!";
	
	private Pair<Integer, Integer> coord;
	/**
	 * 
	 */
	private static final Controller CONTROLLER = MiniGame.CONTROLLER;

	/**
	 * @param p
	 *            coord
	 */
	public GameButton(final Pair<Integer, Integer> p) {
		this.setBackground(Color.WHITE);
		this.setCoord(p);

		this.addActionListener(e -> {

			final GameButton but = ((GameButton) e.getSource());
			Controller.log(this.toString());

			if (CONTROLLER.getGameTable().isInitialRow(this.coord.left)) {
				if (but.getText() == START_LAB) {
					CONTROLLER.startGame();
				}

				if (but.getText() == TIME_LAB) {
					CONTROLLER.getTime().addTime();
					Controller.log("Add Time");
				}

				if (but.getBackground().equals(Color.WHITE)) {
					CONTROLLER.endGame();
				} else {
					CONTROLLER.move();
					CONTROLLER.getScore().setScore();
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
	 * @return Start String
	 */
	public static String getStartString() {
		return START_LAB;
	}

	/**
	 * 
	 * @return Time String 
	 */
	public static String getTimeString() {
		return TIME_LAB;
	}
	
	/**
	 * @return String Default 
	 */
	public static String getDefaultString() {
		return VOID_LAB;
	}

	/**
	 * 
	 */
	@Override
	public String toString() {
		return "Button: [ coord: " + this.getCoord() + ", color: " +  this.getBackground() + " ]";
	}

}
