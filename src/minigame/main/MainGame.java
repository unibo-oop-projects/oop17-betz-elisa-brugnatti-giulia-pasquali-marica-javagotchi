package minigame.main;

import minigame.view.FactoryView;

/**
 * 
 * @author maric
 *
 */
public final class MainGame {

    private MainGame() {
    }

    /**
     * 
     * @param args 
     */
    public static void main(final String[] args) {
        FactoryView.createMiniGame().startGame();
    }
}
