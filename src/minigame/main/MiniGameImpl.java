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
	 */
	@Override
	public final void startGame(final Javagotchi java) {
		MiniGame.getFactoryController().getControllerMiniGame().setGotchi(java);
		MiniGame.getFactoryController().getControllerMiniGame().getMenu().display();
		MiniGame.getFactoryController().getMusic().startAudio();
	}

}
