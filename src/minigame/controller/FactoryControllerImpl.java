package minigame.controller;

import minigame.audio.Music;
import minigame.audio.MusicImpl;
import minigame.view.FactoryView;
import minigame.view.FactoryViewImpl;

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
