package minigame.main;

import javagotchi.controller.home.HomeController;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

/**
 * 
 * @author maric
 *
 */
public final class MainGame {

	private final HomeController hc;
	private final MiniGame minigame;
	private final Thread threadMini;
	
	public MainGame(HomeController hc) {
		this.hc = hc;
		this.minigame = new MiniGameImpl(hc.getJavagotchi());
		this.threadMini = new Thread(minigame);
	}

	/**
	 * 
	 * @param args
	 */
	public void start() {
		threadMini.start();
	}
}

