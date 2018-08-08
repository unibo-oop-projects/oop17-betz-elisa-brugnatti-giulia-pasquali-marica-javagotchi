package minigame.main;

import javagotchi.model.Javagotchi;

/**
 * 
 * @author maric
 *
 */
public class MiniGameImpl implements MiniGame {

	/**
	 *
	 * @param java
	 *            javagotchi chosen
	 */
	public MiniGameImpl(final Javagotchi java) {
		MiniGame.getFactoryController().getControllerMiniGame().getModel().setGotchi(java);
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
