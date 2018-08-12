package minigame.main;

import minigame.controller.FactoryController;
import minigame.controller.FactoryControllerImpl;

/**
 * 
 * @author marica
 *
 */
public interface MiniGame extends Runnable {

    /**
     * Gets Factory Controller instance.
     * 
     * @return Factory Controller instance
     */
    static FactoryController getFactoryController() {
        return new FactoryControllerImpl();
    }
}
