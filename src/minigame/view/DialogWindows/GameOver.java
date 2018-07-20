package minigame.view.DialogWindows;

import java.util.Arrays;
import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;
/**
 * 
 * @author maric
 *
 */
public class GameOver extends OptionPane {

    /**
     * 
     */
    private static final long serialVersionUID = 1383305323764828150L;

    private static final Controller CONTROLLER = ControllerMiniGame.getInstance();
    private static final String GAMESCORE = "Game Score: ";
    private static final String GAMEOVER = "Game Over";
    private static final String BACK = "BACK";
    private static final String REPLAY = "Replay";

    /**
     * 
     * @param frame
     *            frame to close if press BACK
     */
    public GameOver(final JFrame frame) {
        super(frame, GAMESCORE + ControllerMiniGame.getInstance().getModel().getScore(), GAMEOVER,
                JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public final int optionType() {
        final JButton back = new JButton(BACK);
        final JButton replay = new JButton(REPLAY);
        super.setOptions(Arrays.asList(back, replay));
        setEvent();
        return 0;
    }

    @Override
    public final void setEvent() {
        ((AbstractButton) super.getMyOptions().get(0)).addActionListener(e -> {
            super.getFrameclose().dispose();
        });

        ((AbstractButton) super.getMyOptions().get(1)).addActionListener(e -> {
            Controller.log("Click Replay");
            super.getFrameclose().dispose();
            CONTROLLER.reset();
        });
    }

}
