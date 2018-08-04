package minigame.view;

import minigame.view.DialogWindows.GameOver;
import minigame.view.DialogWindows.MiniTutorial;

/**
 * 
 * @author maric
 *
 */
public interface FactoryView {

	/**
	 * 
	 * @return Minitutorial
	 */
	MiniTutorial createMiniTutorial();

	/**
	 * 
	 * @return View GameOver
	 */
	GameOver createViewGameOver();

	/**
	 * 
	 * @return View Pause
	 */
	ViewPause createViewPause();

	/**
	 * 
	 * @return View Game
	 */
	ViewGame createViewGame();

	/**
	 * 
	 * @return
	 */
	OptionsView createViewOptions();

	/**
	 * 
	 * @return
	 */
	MenuMiniGame createMenu();
}
