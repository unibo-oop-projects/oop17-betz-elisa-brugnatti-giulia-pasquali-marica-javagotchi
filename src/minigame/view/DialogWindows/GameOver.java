package minigame.view.DialogWindows;

import java.util.Arrays;
import javax.swing.AbstractButton;
import javax.swing.JButton;
import minigame.controller.ControllerMini;
import minigame.controller.ControllerMiniGame;

/**
 * @author maric
 */
public class GameOver extends OptionPane {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1383305323764828150L;

	private static final ControllerMini CONTROLLER = ControllerMiniGame.getInstance();
	private static final String GAMEOVER = "Game Over";
	private static final String BACK = "BACK";
	private static final String REPLAY = "Replay";

	/**
	 * 
	 */
	public GameOver() {
		super(CONTROLLER.getViewGame(),
				CONTROLLER.getScore().textBestScore() + "\n" + CONTROLLER.getScore().textScore(), GAMEOVER);
	}

	@Override
	public final int optionType() {
		final JButton back = new JButton(BACK);
		final JButton replay = new JButton(REPLAY);
		super.setOptions(Arrays.asList(back, replay));
		setEvent();
		return 0;
	}

	@Override
	public final void setEvent() {
		((AbstractButton) super.getMyOptions().get(0)).addActionListener(e -> {
			ControllerMini.log("Click Back");
			ControllerMini.log("GameState: " + CONTROLLER.getGameState());
			synchronized (CONTROLLER.getMiniGame()) {
				ControllerMini.log("Notify ...");
				CONTROLLER.getMiniGame().notify();
			}
		});

		((AbstractButton) super.getMyOptions().get(1)).addActionListener(e -> {
			ControllerMini.log("Click Replay");
			CONTROLLER.getViewGame().dispose();
			CONTROLLER.reset();
		});
	}
}
