package minigame.main;

import javagotchi.controller.home.HomeController;

/**
 * 
 * @author maric
 *
 */
public class MiniGameImpl implements MiniGame {
	/**
	 * 
	 * @param hc
	 */
	public MiniGameImpl(final HomeController hc) {
		MiniGame.getFactoryController().getControllerMiniGame().setHomeController(hc);
		MiniGame.getFactoryController().getControllerMiniGame().getModel().setGotchi(hc.getJavagotchi());
	}

	@Override
	public final void run() {
		startGame();
	}

	private void startGame() {
		MiniGame.getFactoryController().getControllerMiniGame().getView().getMenu().display();
		MiniGame.getFactoryController().getMusic().startAudio();
	}

}
