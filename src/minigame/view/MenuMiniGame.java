package minigame.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import minigame.main.MiniGame;
import minigame.utility.Utility;

/**
 * 
 * @author maric
 *
 */
public class MenuMiniGame extends  MenuDefault  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 285023351395574949L;

	private final JLabel menu = new JLabel("Menu");
	private static final JButton NEWGAME = new JButton("New Game");
	private static final JButton CONT = new JButton("Continue");
	private static final JButton OPTIONS = new JButton("Options");
	private static final JButton EXIT = new JButton("Exit");

	private static final String PATHIMAGE = "/minigame/MenuImage.jpg";

	/**
	 * 
	 */
	public MenuMiniGame() {
		super();
		this.setTitle(menu.getText());
		final JPanel pane = super.imagePanel(PATHIMAGE);
		pane.add(super.northPanel(menu), BorderLayout.NORTH);
		pane.add(centerPanel(), BorderLayout.CENTER);
		this.isGameSaved();
		this.setEvent();
	}
	
	private void isGameSaved() {
		if (MiniGame.getFactoryController().getControllerMiniGame().getSavedData().existFileSaveGame()) {
			CONT.setEnabled(true);
		} else {
			CONT.setEnabled(false);
		}
	}
	
	@Override
	protected final JPanel centerPanel() {
		final JPanel panel = new JPanel(new GridBagLayout());
		super.setCenterPanel(panel);
		final GridBagConstraints constraints  = super.containerCenterPanel();
		constraints.gridy = 0; 
		panel.add(NEWGAME, constraints);
		constraints.gridy++; 
		panel.add(CONT, constraints);
		constraints.gridy++; 
		panel.add(OPTIONS, constraints);
		constraints.gridy++; 
		panel.add(EXIT, constraints);
		return panel;
	}
	

	@Override
	protected final void setEvent() {
		NEWGAME.addActionListener(e -> {
			Utility.log("Click New Game ...");
			this.hideWindow();
			MiniGame.getFactoryController().getControllerMiniGame().newGame();
		});

		CONT.addActionListener(e -> {
			Utility.log("Click Continue ...");
			this.hideWindow();
			MiniGame.getFactoryController().getControllerMiniGame().continueGame();
		});

		OPTIONS.addActionListener(e -> {
			Utility.log("Click Options ...");
			this.hideWindow();
			MiniGame.getFactoryController().getFactoryView().createViewOptions().display();
		});

		EXIT.addActionListener(e -> {
			Utility.log("Click Exit ...");
			MiniGame.getFactoryController().getControllerMiniGame().exit();
			this.dispose();
		});
	}

	/**
	 * 
	 * @param cond
	 */
	public void setEnableContinueGame(final boolean cond) {
		CONT.setEnabled(cond);
	}
}
