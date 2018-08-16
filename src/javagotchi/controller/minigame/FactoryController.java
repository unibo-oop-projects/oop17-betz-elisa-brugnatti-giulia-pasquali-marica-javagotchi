package javagotchi.controller.minigame;

import javagotchi.controller.minigame.audio.Music;
import javagotchi.view.minigame.FactoryView;

/**
 * 
 * @author marica
 *
 */
public interface FactoryController {

    /**
     * Gets Factory View.
     * 
     * @return FactoryView instance
     */
    FactoryView getFactoryView();

    /**
     * Gets ControllerMiniGame.
     * 
     * @return Factory ControllerMiniGame
     */
    ControllerMiniGame getControllerMiniGame();

    /**
     * Gets Music instance.
     * 
     * @return the Music instance
     */
    Music getMusic();
}
