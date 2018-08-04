package minigame.view.component;

import java.awt.Color;

import org.apache.commons.lang3.Pair;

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
	public final PauseButton createPauseButton(final Color colourBack) {
		return new PauseButton(colourBack);
	}

	@Override
	public final GameButton createGameButton(final Pair<Integer, Integer> coord) {
		return new GameButton(coord);
	}

	@Override
	public final TimeProgress createTimeProgress(final int width) {
		return new TimeProgress(width);
	}

	@Override
	public final MusicButton createMusicButton() {
		return new MusicButton();
	}

}
