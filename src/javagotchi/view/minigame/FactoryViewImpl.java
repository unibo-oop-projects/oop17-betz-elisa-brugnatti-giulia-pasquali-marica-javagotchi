package javagotchi.view.minigame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import javagotchi.controller.minigame.main.MiniGame;
import javagotchi.utility.Utility;
import javagotchi.view.minigame.component.GameButton;

/**
 * 
 * @author marica
 *
 */
public class FactoryViewImpl implements FactoryView {

    @Override
    public final MenuMiniGame createMenu() {
        return new MenuMiniGame();
    }

    @Override
    public final OptionsMenu createViewOptions() {
        return new OptionsMenu();
    }

    @Override
    public final PauseMenu createViewPause() {
        return new PauseMenu();
    }

    @Override
    public final ViewMiniGame createViewMiniGame(final List<GameButton> list) {
        return new ViewMiniGame(list);
    }

    @Override
    public final BestView createBestView() {
        return new BestView();
    }

    @Override
    public final void createDialogGameOver() {
        final String mex = MiniGame.getFactoryController().getControllerMiniGame().getModel().getScore()
                .getStringBestScore() + "\n"
                + MiniGame.getFactoryController().getControllerMiniGame().getModel().getScore().getStringScore();
        final List<Object> options = new ArrayList<>();
        final JButton back = new JButton("Back");
        final JButton replay = new JButton("Replay");
        options.addAll(Arrays.asList(back, replay));
        ((AbstractButton) options.get(0)).addActionListener(e -> {
            Utility.log("Click Back ...");
            MiniGame.getFactoryController().getControllerMiniGame().backToMenu();
        });

        ((AbstractButton) options.get(1)).addActionListener(e -> {
            Utility.log("Click Replay ...");
            MiniGame.getFactoryController().getControllerMiniGame().resetGame();
        });

        JOptionPane.showOptionDialog(
                MiniGame.getFactoryController().getControllerMiniGame().getView().getViewMiniGame(), mex, "Game Over",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options.toArray(),
                options.stream().findFirst().get());
    }

    @Override
    public final void createMiniTutorial() {
        MiniTutorial.create().load();
    }

    @Override
    public final ViewMiniGame createViewMiniGame() {
        return new ViewMiniGame();
    }

}
