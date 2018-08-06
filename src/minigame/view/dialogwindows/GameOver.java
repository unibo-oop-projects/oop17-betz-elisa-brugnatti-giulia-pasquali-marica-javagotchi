package minigame.view.dialogwindows;

import java.util.Arrays;
import javax.swing.AbstractButton;
import javax.swing.JButton;

import minigame.main.MiniGame;
import minigame.utility.Utility;
/**
 * 
 * @author maric
 *
 */
public class GameOver extends OptionPane {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1383305323764828150L;

	//private static final ControllerMini CONTROLLER = MiniGame.getFactoryController().getControllerMiniGame();
	private static final String GAMEOVERNAME = "Game Over";
	private static final String BACK = "Back";
	private static final String REPLAY = "Replay";

	/**
	 * 
	 */

	public GameOver() {
		super(MiniGame.getFactoryController().getControllerMiniGame().getViewMiniGame(),
				MiniGame.getFactoryController().getControllerMiniGame().getScore().textBestScore() + "\n"
						+ MiniGame.getFactoryController().getControllerMiniGame().getScore().textScore(),
				GAMEOVERNAME);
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
			Utility.log("Click Back ...");
			MiniGame.getFactoryController().getControllerMiniGame().backToMenu();
		});

		((AbstractButton) super.getMyOptions().get(1)).addActionListener(e -> {
			Utility.log("Click Replay");
			MiniGame.getFactoryController().getControllerMiniGame().resetGame();
		});
	}

}
