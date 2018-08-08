package minigame.view.component;

import javax.swing.JButton;
import javax.swing.JProgressBar;

import org.apache.commons.lang3.Pair;

/**
 * 
 * @author maric
 *
 */
public interface FactoryComponent {

	/**
	 * 
	 * @return instance of PauseButton
	 */
	JButton createPauseButton();

	/**
	 * @param coord 
	 * @return instance of GameButton
	 */
	GameButton createGameButton(Pair<Integer, Integer> coord);

	/**
	 * @param width 
	 * @return TimeProgress
	 */
	JProgressBar createTimeProgress(int width);

	/**
	 * 
	 * @return Music Button
	 */
	MusicButton createMusicButton();
}
