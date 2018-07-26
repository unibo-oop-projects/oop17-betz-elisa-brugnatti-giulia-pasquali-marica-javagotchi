package minigame.view;

import minigame.view.DialogWindows.GameOver;
import minigame.view.DialogWindows.MiniTutorial;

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
	public final MiniTutorial createMiniTutorial() {
		return new MiniTutorial();
	}

	@Override
	public final GameOver createViewGameOver() {
		return new GameOver();
	}

	@Override
	public final ViewPause createViewPause() {
		return new ViewPause();
	}

	@Override
	public final ViewGame createViewGame() {
		return new ViewGame();
	}

}
