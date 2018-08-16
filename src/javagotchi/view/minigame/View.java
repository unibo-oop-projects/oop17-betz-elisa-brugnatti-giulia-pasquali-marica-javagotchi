package javagotchi.view.minigame;

/**
 * 
 * @author marica
 *
 */
public interface View {

    /**
     * Gets main menu.
     * 
     * @return {@link MenuMiniGame}
     */
    MenuMiniGame getMainMenu();

    /**
     * Gets game view.
     * 
     * @return {@link ViewMiniGame}
     */
    ViewMiniGame getViewMiniGame();

    /**
     * Sets game view.
     * 
     * @param viewMiniGame
     *            new game view
     */
    void setViewMiniGame(ViewMiniGame viewMiniGame);

    /**
     * Update the time progress with the method {@link ViewMiniGameInterface#setTime(int)}.
     * 
     * @param sec
     *            new seconds
     */
    void updateTimeGui(int sec);

    /**
     * Update the score text  with the method {@link ViewMiniGameInterface#setScore(String)}.
     * 
     * @param textScore
     *            new score text
     */
    void updateScoreGui(String textScore);

}
