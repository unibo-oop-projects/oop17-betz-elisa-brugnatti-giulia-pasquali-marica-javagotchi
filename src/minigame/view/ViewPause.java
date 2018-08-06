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
public final class ViewPause extends MenuDefault {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1268905697508565448L;
	private static final double RATE_HEIGHT = 700.0 / FrameDefault.getDimensionDefaultScreen().height;
	private final JLabel paused = new JLabel("Pause");
	private final JButton salve = new JButton("Salved");

	private final JButton reset = new JButton("Reset");
	private final JButton resume = new JButton("Resume");
	private final JButton back = new JButton("Back");
	
	private static final String PATHIMAGE = "/minigame/PauseImage.jpg";

	/**
	 * 
	 */
	public ViewPause() {
		super(RATE_HEIGHT);
		this.setTitle(paused.getText());
		final JPanel pane = super.imagePanel(PATHIMAGE);
		pane.add(super.northPanel(paused), BorderLayout.NORTH);
		pane.add(centerPanel(), BorderLayout.CENTER);
		this.setEvent();
	}

	@Override
	protected JPanel centerPanel() {
		final JPanel panel = new JPanel(new GridBagLayout());
		super.setCenterPanel(panel);
		final GridBagConstraints constraints  = super.containerCenterPanel();
		constraints.gridy = 0; 
		panel.add(super.getMusic(), constraints);
		constraints.gridy++; 
		panel.add(salve, constraints);
		constraints.gridy++; 
		panel.add(resume, constraints);
		constraints.gridy++;
		panel.add(reset, constraints);
		constraints.gridy++;
		panel.add(back, constraints);
		return panel;
	}

	@Override
	protected void setEvent() {

		salve.addActionListener(e -> {
			Utility.log("Click Salve ...");
			MiniGame.getFactoryController().getControllerMiniGame().salveGame();
			this.hideWindow();
		});

		resume.addActionListener(e -> {
			Utility.log("Click Resume ...");
			this.hideWindow();
			MiniGame.getFactoryController().getControllerMiniGame().resumeGame();
		});

		reset.addActionListener(e -> {
			Utility.log("Click Reset");
			this.hideWindow();
			MiniGame.getFactoryController().getControllerMiniGame().resetGame();
		});

		back.addActionListener(e -> {
			Utility.log("Click Back ...");
			this.hideWindow();
			MiniGame.getFactoryController().getControllerMiniGame().backToMenu();
		});
	}

}
