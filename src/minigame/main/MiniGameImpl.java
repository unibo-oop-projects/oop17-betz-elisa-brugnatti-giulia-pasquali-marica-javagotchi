package minigame.main;

import minigame.controller.ControllerMini;
import minigame.model.GameState;

/**
 * 
 * @author maric
 *
 */
public class MiniGameImpl implements MiniGame {

	/**
	 * 
	 */
	private static final ControllerMini CONTROLLER = MiniGame.getControllerMiniGame();

	@Override
	public final void startGame() {
		// ControllerMiniGame.getFactoryView().createMiniTutorial();
		//CONTROLLER.getViewGame().display();
		CONTROLLER.getMenu().display();
		CONTROLLER.setMiniGame(this);

		synchronized (this) {
			try {
				ControllerMini.log("Wait ...");
				this.wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		//CONTROLLER.getViewGame().dispose();
	}

	@Override
	public final boolean isOver() {
		return CONTROLLER.getGameState().equals(GameState.OVER);
	}

}
