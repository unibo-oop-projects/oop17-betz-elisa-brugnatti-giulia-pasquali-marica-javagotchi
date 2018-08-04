package minigame.view.component;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import minigame.controller.ControllerMini;
import minigame.main.MiniGame;
import minigame.utility.Utility;

/**
 * 
 * @author maric
 *
 */
public class PauseButton extends JButton implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3758045412557821704L;
	private static final ControllerMini CONTROLLER = MiniGame.getControllerMiniGame();
	private static final int WIDTH = 50;
	private static final int HEIGHT = 50;
	private static final String PATHICON = "/minigame/pause.png";

	/**
	 * 
	 * @param colourBack
	 */
	public PauseButton(final Color colourBack) {
		super();
		this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
		this.setBackground(colourBack);
		this.setFocusable(false);
		this.setBorderPainted(false);
		this.setFocusPainted(false);
		this.setContentAreaFilled(false);
		this.setIcon(Utility.createIcon(PATHICON, WIDTH, HEIGHT));
		this.addActionListener(this);
	}

	@Override
	public final void actionPerformed(final ActionEvent arg0) {
		ControllerMini.log("Click Pause ...");
		CONTROLLER.getViewGame().setEnabled(false);
		CONTROLLER.pauseGame();
	}

}
