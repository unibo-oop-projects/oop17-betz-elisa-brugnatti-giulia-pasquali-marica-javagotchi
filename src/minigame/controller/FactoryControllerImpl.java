package minigame.controller;

import minigame.audio.Music;
import minigame.audio.MusicImpl;
import minigame.model.FactoryModel;
import minigame.model.FactoryModelImpl;
import minigame.view.FactoryView;
import minigame.view.FactoryViewImpl;
import minigame.view.component.FactoryComponent;
import minigame.view.component.FactoryComponentImpl;

/**
 * 
 * @author maric
 *
 */
public class FactoryControllerImpl implements FactoryController  {

	/**
	 * 
	 */
	@Override
	public FactoryComponent getFactoryComponent() {
		return new FactoryComponentImpl();
	}

	@Override
	public final FactoryView getFactoryView() {
		return new FactoryViewImpl();
	}

	@Override
	public final FactoryModel getFactoryModel() {
		return new FactoryModelImpl();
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
