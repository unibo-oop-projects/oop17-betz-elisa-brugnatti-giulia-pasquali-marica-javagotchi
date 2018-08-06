package minigame.view;

import java.util.List;

import minigame.view.component.GameButton;
import minigame.view.dialogwindows.GameOver;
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
	public final GameOver createViewGameOver() {
		return new GameOver();
	}

	@Override
	public final BestView createBestView() {
		return new BestView();
	}

}
