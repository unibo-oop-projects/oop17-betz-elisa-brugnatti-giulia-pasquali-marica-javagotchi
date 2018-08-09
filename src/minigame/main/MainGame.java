package minigame.main;

import javagotchi.controller.home.HomeController;

/**
 * 
 * @author maric
 *
 */
public final class MainGame {

	/**
	 * 
	 */
	private final Thread threadMini;

	/**
	 * 
	 * @param hc
	 */
	public MainGame(final HomeController hc) {
		this.threadMini = new Thread(new MiniGameImpl(hc));
	}

	/**
	 * 
	 * @param args
	 */
	public void start() {
		threadMini.start();
	}
}

