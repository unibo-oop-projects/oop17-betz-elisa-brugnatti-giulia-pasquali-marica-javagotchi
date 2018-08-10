package minigame.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import minigame.controller.ControllerMiniGame;
import minigame.main.MiniGame;
import minigame.utility.Utility;

/**
 * 
 * @author maric
 *
 */
public class OptionsView   extends MenuDefault {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1268905697508565448L;

	private final JLabel optionsLab = new JLabel("Options");
	private final JButton minitut = new JButton("Tutorial");
	private final JButton back = new JButton("Back");
	private final JButton classification = new JButton("Classification");

	private static final String PATHIMAGE = "/minigame/OptionsImage.jpg";

	/**
	 * 
	 */
	public OptionsView() {
		super();
		this.setTitle(optionsLab.getText());
		final JPanel pane = super.imagePanel(PATHIMAGE);
		pane.add(super.northPanel(optionsLab), BorderLayout.NORTH);
		pane.add(centerPanel(), BorderLayout.CENTER);
		this.setEvent();
	}

	@Override
	protected final JPanel centerPanel() {
		final JPanel panel = new JPanel(new GridBagLayout());
		super.setCenterPanel(panel);
		final GridBagConstraints constraints  = super.containerCenterPanel();
		constraints.gridy = 0; 
		panel.add(super.getMusic(), constraints);
		constraints.gridy++; 
		panel.add(minitut, constraints);
		constraints.gridy++; 
		panel.add(classification, constraints);
		constraints.gridy++; 
		panel.add(back, constraints);
		this.isGamePlayed();
		return panel;
	}
	
	private void isGamePlayed() {
		if (MiniGame.getFactoryController().getControllerMiniGame().getSavedData().existFileBestScore()) {
			classification.setEnabled(true);
		} else {
			classification.setEnabled(false);
		}
	}

	@Override
	protected final void setEvent() {

		minitut.addActionListener(e -> {
			Utility.log("Click Tutorial ...");
			MiniGame.getFactoryController().getFactoryView().createMiniTutorial();
		});

		classification.addActionListener(e -> {
			Utility.log("Click Classification ...");
			MiniGame.getFactoryController().getFactoryView().createBestView().display();
		});

		back.addActionListener(e -> {
			Utility.log("Click Back ...");
			this.hideWindow();
			MiniGame.getFactoryController().getControllerMiniGame().getView().getMenu().display();
		});
	}	
}
