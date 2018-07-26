package minigame.view.component;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JProgressBar;
import javax.swing.plaf.basic.BasicProgressBarUI;

import minigame.main.MiniGame;

/**
 * 
 * @author maric
 *
 */
public class TimeProgress extends JProgressBar {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3182336107450205612L;
	private static final int MIN = 0;
	private static final int MAX = MiniGame.getControllerMiniGame().getTime().getSeconds();
	private static final int HEIGHT = 25;
	
	/**
	 * 
	 * @param width
	 */
	public TimeProgress(final int width) {
		this.setPreferredSize(new Dimension(width, HEIGHT));
		this.setValue(MAX);
		this.setMinimum(MIN);
		this.setMaximum(MAX);
		this.setStringPainted(true);
		this.setString(String.valueOf(MAX));
		this.setBackground(Color.red);
		this.setForeground(Color.green);

		this.setUI(new BasicProgressBarUI() {
			protected Color getSelectionBackground() {
				return Color.black;
			}

			protected Color getSelectionForeground() {
				return Color.black;
			}
		});
	}

}
