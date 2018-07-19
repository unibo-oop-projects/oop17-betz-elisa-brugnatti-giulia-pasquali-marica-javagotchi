package minigame.view;

import minigame.controller.ControllerMiniGame;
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
     * @return MiniGame
     */
    static MiniGame createMiniGame() {
        return new MiniGameImpl();
    }

    /**
     * 
     * @return ViewStart
     */
    static MiniTutorial createMiniTutorial() {
        return new MiniTutorial();
    }

    /**
     * 
     * @return ViewGame
     */
    static ViewGame createViewGame() {
        return new ViewGame();
    }

    /**
     * 
     * @return ViewPause
     */
    static ViewPause createViewPause() {
        return new ViewPause();
    }

    /**
     * @return ViewGameOver
     */
    static GameOver createViewGameOver() {
        return new GameOver(ControllerMiniGame.getInstance().createViewGame());
    }
}
