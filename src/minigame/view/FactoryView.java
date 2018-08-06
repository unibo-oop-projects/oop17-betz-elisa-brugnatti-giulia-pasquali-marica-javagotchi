package minigame.view;

import java.util.List;

import minigame.view.dialogwindows.GameOver;
import minigame.view.dialogwindows.MiniTutorial;

/**
 * 
 * @author maric
 *
 */
public interface FactoryView {

	/**
	 * 
	 * @return Menu view
	 */
	MenuMiniGame createMenu();
	
	/**
	 * 
	 * @return View Options
	 */
	OptionsView createViewOptions();

	/**
	 * 
	 * @return View Pause
	 */
	ViewPause createViewPause();

	/**
	 * 
	 * @param list of GameButton 
	 * @return View Game
	 */
	ViewMiniGame createViewMiniGame(List<minigame.view.component.GameButton> list);

	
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
	 * @return Best score view
	 */
	BestView createBestView();
}
