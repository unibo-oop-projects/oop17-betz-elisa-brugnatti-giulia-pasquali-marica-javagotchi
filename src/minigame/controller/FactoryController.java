package minigame.controller;

import minigame.audio.Music;
import minigame.view.FactoryView;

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
