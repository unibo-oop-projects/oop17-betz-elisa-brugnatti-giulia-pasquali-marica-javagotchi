package minigame.view;

import minigame.controller.ControllerMiniGame;

/**
 * 
 * @author maric
 *
 */
public class MiniGameImpl implements MiniGame {

    @Override
    public final void startGame() {
        ControllerMiniGame.getInstance().createViewGame().display();

        ControllerMiniGame.getInstance().createMiniTutorial();
    }

}
