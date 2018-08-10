package minigame.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import minigame.main.MiniGame;
import minigame.utility.Utility;
import minigame.view.component.GameButton;
import minigame.view.dialogwindows.MiniTutorial;

/**
 * 
 * @author maric
 *
 */
public class FactoryViewImpl implements FactoryView {

	/**
	 * 
	 */
	@Override
	public final MenuMiniGame createMenu() {
		return new MenuMiniGame();
	}

	@Override
	public final OptionsView createViewOptions() {
		return new OptionsView();
	}

	@Override
	public final ViewPause createViewPause() {
		return new ViewPause();
	}
	
	@Override
	public final ViewMiniGame createViewMiniGame(final List<GameButton> list) {
		return new ViewMiniGame(list);
	}

	@Override
	public final MiniTutorial createMiniTutorial() {
		return new MiniTutorial();
	}

	@Override
	public final BestView createBestView() {
		return new BestView();
	}

	@Override
	public final void createViewGameOver() {
		final String mex = MiniGame.getFactoryController().getControllerMiniGame().getModel().getScore().textBestScore() + "\n"
				+ MiniGame.getFactoryController().getControllerMiniGame().getModel().getScore().textScore();
		final List<Object> options = new ArrayList<>();
		final JButton back = new JButton("Back");
		final JButton replay = new JButton("Replay");
		options.addAll(Arrays.asList(back, replay));
		((AbstractButton) options.get(0)).addActionListener(e -> {
			Utility.log("Click Back ...");
			MiniGame.getFactoryController().getControllerMiniGame().backToMenu();
		});

		((AbstractButton) options.get(1)).addActionListener(e -> {
			Utility.log("Click Replay");
			MiniGame.getFactoryController().getControllerMiniGame().resetGame();
		});

		JOptionPane.showOptionDialog(
				MiniGame.getFactoryController().getControllerMiniGame().getView().getViewMiniGame(),
				mex,
				"Game Over", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options.toArray(),
				options.stream().findFirst().get());
	}

}
