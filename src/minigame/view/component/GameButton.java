package minigame.view.component;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.JButton;

import org.apache.commons.lang3.Pair;

import javagotchi.model.information.Avatar;
import minigame.controller.ControllerMini;
import minigame.main.MiniGame;
import minigame.utility.Utility;

/**
 * 
 * @author maric
 *
 */
public class GameButton extends JButton implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5145531697585249604L;

	private static final ControllerMini CONTROLLER = MiniGame.getControllerMiniGame();
	private static final String START_LAB = "START!";
	private Pair<Integer, Integer> coord;
	private boolean isButtonTime = false;
	private static final Icon ICONTIME = GameButtonIcon.createTimeIcon();
	private static final Icon ICONAVATAR = null; // = GameButtonIcon.createAvatarIcon(Avatar.PANDA);
	/**
	 * @param p
	 *            coord
	 */
	public GameButton(final Pair<Integer, Integer> p) {
		this.setBackground(Color.WHITE);
		this.setCoord(p);
		this.addActionListener(this);
	}
	
	@Override
	public final void actionPerformed(final ActionEvent e) {
		ControllerMini.log(this.toString());

		if (this.isRowOfGame()) {
			if (this.getText() == START_LAB) {
				CONTROLLER.startGame();
			}

			if (this.isButtonTime) {
				CONTROLLER.getTime().addTime();
				ControllerMini.log("Add Time");
			}

			if (this.getBackground().equals(Color.WHITE)) {
				this.setBackground(Color.RED);
				CONTROLLER.endGame();
			} else {
				CONTROLLER.move();
				CONTROLLER.getScore().setScore();
				CONTROLLER.getViewGame().setWorld();
			}
		}
	}
	
	private boolean isRowOfGame() {
		return this.coord.left == CONTROLLER.getGameTable().getInitialRow();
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
	 * @param cond
	 *            if is true add time
	 */
	public void setAsButtonTime(final boolean cond) {
		isButtonTime = cond;
	}
	
	/**
	 * 
	 */
	public void setTextStart() {
		this.setText(START_LAB);
	}

	/**
	 * 
	 * @return Start String
	 */
	public boolean isGameButtonStart() {
		return this.getText() == START_LAB;
	}

	/**
	 * 
<<<<<<< HEAD
	 * @return Time String
=======
>>>>>>> refs/remotes/origin/master
	 */
	public void setIcon() {
		if (this.isButtonTime) {
			this.setIcon(ICONTIME);
		} else {
			this.setIcon(ICONAVATAR);
		}
	}

	/**
	 */
	public void reset() {
		this.setBackground(Color.WHITE);
		this.setIcon(null);
		this.setEnabled(true);
		this.setAsButtonTime(false);
	}

	/**
	 * 
	 */
	@Override
	public String toString() {
		return "Button: [ coord: " + this.getCoord() + ", color: " + this.getBackground() + " ]";
	}

	/**
	 * 
	 * @author maric
	 *
	 */
	private static final class GameButtonIcon {

		/**
		 * 
		 */
		private static final String PATH_TIME = "res/minigame/time.gif";
		private static final int HEIGHT_TIME = 100;
		private static final int WIDTH_TIME = 100;

		/**
		 * 
		 */
		private static String pathAvatar;
		private static final int HEIGHT_AVATAR = 80;
		private static final int WIDTH_AVATAR = 80;

		private GameButtonIcon() {
		}

		/**
		 * 
		 * @return icon time
		 */
		public static Icon createTimeIcon() {
			return Utility.createIcon(PATH_TIME, WIDTH_TIME, HEIGHT_TIME);
		}

		/**
		 * @param avatar
		 * @return icon avatar
		 */
		public static Icon createAvatarIcon(final Avatar avatar) {
			selectedAvatar(avatar);
			return Utility.createIcon(pathAvatar, WIDTH_AVATAR, HEIGHT_AVATAR);
		}

		private static void selectedAvatar(final Avatar avatar) {
			switch (avatar) {
			case FOX:
				pathAvatar = "res/home/fox.gif";
				break;
			case CAT:
				pathAvatar = "res/home/cat.gif";
				break;
			case PANDA:
				pathAvatar = "res/home/panda.gif";
				break;
			default:
				break;
			}
		}
	}

}
