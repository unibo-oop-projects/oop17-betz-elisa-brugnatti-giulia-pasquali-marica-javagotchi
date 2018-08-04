package minigame.view.component;

import java.awt.Color;

import org.apache.commons.lang3.Pair;

/**
 * 
 * @author maric
 *
 */
public interface FactoryComponent {

	/**
	 * @param colourBack 
	 * @return instance of PauseButton
	 */
	PauseButton createPauseButton(Color colourBack);

	/**
	 * @param coord 
	 * @return instance of GameButton
	 */
	GameButton createGameButton(Pair<Integer, Integer> coord);

	/**
	 * @param width 
	 * @return TimeProgress
	 */
	TimeProgress createTimeProgress(int width);

	/**
	 * 
	 * @return Music Button
	 */
	MusicButton createMusicButton();
}
