package javagotchi.controller.minigame;

import javagotchi.controller.minigame.audio.Music;
import javagotchi.controller.minigame.audio.MusicImpl;
import javagotchi.view.minigame.FactoryView;
import javagotchi.view.minigame.FactoryViewImpl;

/**
 * 
 * @author marica
 *
 */
public class FactoryControllerImpl implements FactoryController {

    @Override
    public final FactoryView getFactoryView() {
        return new FactoryViewImpl();
    }

    @Override
    public final ControllerMiniGame getControllerMiniGame() {
        return ControllerMiniGameImpl.getInstance();
    }

    @Override
    public final Music getMusic() {
        return MusicImpl.getInstance();
    }
}
