package minigame.view.component;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JProgressBar;
import javax.swing.plaf.basic.BasicProgressBarUI;

import org.apache.commons.lang3.Pair;

import minigame.main.MiniGame;

/**
 * 
 * @author maric
 *
 */
public class FactoryComponentImpl implements FactoryComponent {

	/**
	 * 
	 */
	@Override
	public final PauseButton createPauseButton() {
		return new PauseButton();
	}

	@Override
	public final GameButton createGameButton(final Pair<Integer, Integer> coord) {
		return new GameButton(coord);
	}

	@Override
	public final JProgressBar createTimeProgress(final int width) {

		final int min = 0;
		final int max = MiniGame.getFactoryController().getControllerMiniGame().getTime().getTimeStart();
		final int height = 25;
		final JProgressBar progress = new JProgressBar();

		progress.setPreferredSize(new Dimension(width, height));
		progress.setValue(max);
		progress.setMinimum(min);
		progress.setMaximum(max);
		progress.setStringPainted(true);
		progress.setString(String.valueOf(max));
		progress.setBackground(Color.red);
		progress.setForeground(Color.green);

		progress.setUI(new BasicProgressBarUI() {
			protected Color getSelectionBackground() {
				return Color.black;
			}

			protected Color getSelectionForeground() {
				return Color.black;
			}
		});

		return progress;
	}

	@Override
	public final MusicButton createMusicButton() {
		return new MusicButton();
	}

}
