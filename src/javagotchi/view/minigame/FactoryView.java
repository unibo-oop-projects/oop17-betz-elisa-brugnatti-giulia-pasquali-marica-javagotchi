package javagotchi.view.minigame;

import java.util.List;

import javagotchi.view.minigame.component.GameButton;

/**
 * 
 * @author marica
 *
 */
public interface FactoryView {

    /**
     * Create a main menu.
     * 
     * @return {@link MenuMiniGame}
     */
    MenuMiniGame createMenu();

    /**
     * Create a options menu.
     * 
     * @return {@link OptionsMenu}
     */
    OptionsMenu createViewOptions();

    /**
     * Create pause menu.
     * 
     * @return {@link PauseMenu}
     */
    PauseMenu createViewPause();

    /**
     * Create a game view with a list of game button.
     * @return {@link ViewMiniGame}
     */
    ViewMiniGame createViewMiniGame();

    /**
     * Create a game view with a list of game button.
     * 
     * @param list
     *            {@link ViewMiniGame#getButtons()}
     * @return {@link ViewMiniGame}
     */
    ViewMiniGame createViewMiniGame(List<GameButton> list);

    /**
     * Create a view for classification of best score.
     * 
     * @return {@link BestView}
     */
    BestView createBestView();

    /**
     * Create a windows dialog to indicate the game is over.
     */
    void createDialogGameOver();

    /**
     * Create a view for Minitutorial of MiniGame.
     */
    void createMiniTutorial();
}
