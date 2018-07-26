package minigame.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import minigame.controller.ControllerMini;
import minigame.controller.ControllerMiniGame;
import minigame.main.MiniGame;
import minigame.model.GameState;
import minigame.view.component.FrameDefault;

/**
 * 
 * @author maric
 *
 */
public final class ViewPause extends FrameDefault {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1268905697508565448L;
	private static final double RATE_WIDTH = 300.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.width;
	private static final double RATE_HEIGHT = 300.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.height;
	private static final ControllerMini CONTROLLER = MiniGame.getControllerMiniGame();

	private final JLabel paused = new JLabel(GameState.PAUSE.toString());
	private final JButton sound = new JButton("Sound");
	private final JButton music = new JButton("Music");
	private final JButton minitut = new JButton("Tutorial");
	private final JButton reset = new JButton("Reset");
	private final JButton resume = new JButton("Resume");

	/**
	 * 
	 */
	public ViewPause() {
		super(RATE_WIDTH, RATE_HEIGHT);
		setPanels();
	}

	/**
	 * 
	 */
	private void setPanels() {

		// north panel
		final JPanel northPanel = new JPanel(new FlowLayout());
		this.getContentPane().add(northPanel, BorderLayout.NORTH);

		paused.setForeground(Color.red);
		northPanel.add(paused);

		// sound panel
		final JPanel soundPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		this.getContentPane().add(soundPanel, BorderLayout.CENTER);

		soundPanel.add(sound);
		soundPanel.add(music);
		soundPanel.add(minitut);

		// south panel
		final JPanel southPanel = new JPanel(new FlowLayout());
		this.getContentPane().add(southPanel, BorderLayout.SOUTH);
		southPanel.add(reset);
		southPanel.add(resume);

		this.setEvent();

	}

	private void setEvent() {

		music.addActionListener(e -> {
			ControllerMini.log("Click Music ...");
		});

		sound.addActionListener(e -> {
			ControllerMini.log("Click Sound ...");
		});

		minitut.addActionListener(e -> {
			ControllerMini.log("Click Tutorial ...");
			ControllerMiniGame.getFactoryView().createMiniTutorial();
		});

		reset.addActionListener(e -> {
			ControllerMini.log("Click Reset ...");
			this.dispose();
			CONTROLLER.reset();
		});

		resume.addActionListener(e -> {
			ControllerMini.log("Click Resume ...");
			this.dispose();
			CONTROLLER.resumeGame();
		});
	}

}
