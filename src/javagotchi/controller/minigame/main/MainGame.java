package javagotchi.controller.minigame.main;

import javagotchi.controller.home.HomeController;

/**
 * 
 * @author marica
 *
 */
public final class MainGame {

    private final Thread threadMini;

    /**
     * Constructor for the MainGame.
     * 
     * @param hc
     *            Home Controller
     */
    public MainGame(final HomeController hc) {
        this.threadMini = new Thread(new MiniGameImpl(hc));
    }

    /**
     * Starts minigame thread.
     */
    public void start() {
        threadMini.start();
    }
}

