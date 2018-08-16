package javagotchi.view.minigame;

import javax.swing.SwingUtilities;

import javagotchi.controller.minigame.main.MiniGame;

/**
 * 
 * @author marica
 *
 */
public class ViewImpl implements View {

    /**
     * Constructor for ViewImpl.
     */
    private MenuMiniGame menu;
    private ViewMiniGame actualGame;

    @Override
    public final MenuMiniGame getMainMenu() {
        if (menu == null) {
            menu = MiniGame.getFactoryController().getFactoryView().createMenu();
        }
        return menu;
    }

    @Override
    public final ViewMiniGame getViewMiniGame() {
        return actualGame;
    }

    @Override
    public final void setViewMiniGame(final ViewMiniGame viewMiniGame) {
        actualGame = viewMiniGame;
    }

    @Override
    public final void updateTimeGui(final int sec) {
        if (this.isInUseViewGame()) {
            SwingUtilities.invokeLater(() -> actualGame.setTime(sec));
        }
    }

    @Override
    public final void updateScoreGui(final String textScore) {
        if (this.isInUseViewGame()) {
            SwingUtilities.invokeLater(() -> actualGame.setScore(textScore));
        }
    }

    private boolean isInUseViewGame() {
        return actualGame != null;
    }

}
