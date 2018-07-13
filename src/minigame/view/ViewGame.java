package minigame.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.apache.commons.lang3.Pair;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;
import minigame.model.GameState;
import minigame.utility.Utility;
import minigame.view.component.FrameDefault;
import minigame.view.component.GameButton;

/**
 * 
 * @author maric
 *
 */
public final class ViewGame extends FrameDefault {

    /**
     * 
     */
    private static final long serialVersionUID = 7089303176083988074L;
    private static final double RATE_WIDTH = 600.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.getWidth();
    private static final double RATE_HEIGHT = 850.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.getHeight();
    private static final double RATE_HEIGHT_GAME = 800.0 / 850.0;

    private final int heightPanelGame = (int) (this.getHeight() * RATE_HEIGHT_GAME);

    private static final Controller CONTROLLER = ControllerMiniGame.getInstance();
    private static final int ROW = CONTROLLER.getModel().getRow();
    private static final int COL = CONTROLLER.getModel().getCol();

    private static final String TEXT_START_TIME = "Time: ";
    private static JLabel timeLabel = new JLabel(TEXT_START_TIME + CONTROLLER.getTimeStart());
    private static JLabel scoreLabel = new JLabel("Score: 0");


    private static final JPanel PANELGAME = new JPanel(new GridLayout(ROW, COL));

    /**
     * 
     */
    public ViewGame() {
        super(RATE_WIDTH, RATE_HEIGHT);
        setPanels();
    }

    /**
     * 
     */
    private void setPanels() {

        // panello State
        final JPanel panelNorth = new JPanel(new GridLayout(1, 3, 100, 100));
        panelNorth.setMinimumSize(new Dimension(this.getWidth(), this.getHeight() - heightPanelGame));

        final JButton pause = new JButton("Pause");

        panelNorth.add(pause);
        panelNorth.add(timeLabel);
        panelNorth.add(scoreLabel);
        this.getContentPane().add(panelNorth, BorderLayout.NORTH);

        // Panello Game
        PANELGAME.setSize(new Dimension(this.getWidth(), heightPanelGame));

        setWorldGame(PANELGAME);

        this.getContentPane().add(PANELGAME);

        setEvents(pause);

    }

    private void setEvents(final JButton pause) {
        pause.addActionListener(e -> {
            Controller.log("Click Pause");
            CONTROLLER.setGameState(GameState.PAUSE);
            CONTROLLER.createViewPause().display();
            CONTROLLER.getTime().stopTimer();
        });

        CONTROLLER.getModel().getCoord().keySet().forEach(b -> b.addActionListener(e -> {
            JButton but = ((JButton) e.getSource());
            Controller.log("Button: " + CONTROLLER.getModel().getCoord().get(but) + " -> Color: "
                    + but.getBackground().toString());
        }));
    }

    private void setWorldGame(final JPanel south) {
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COL; j++) {
                final GameButton button = new GameButton(i, j);
                // testare con JUnit
                CONTROLLER.addCoord(button, button.getCoord());
                south.add(button);
            }
            if (i != ROW - 1) {
                repaintGameButton(i);
            }
        }
    }

    private void repaintGameButton(final int row) {
        final int rand = Utility.generateRandom(ROW, false).intValue();

        for (final Map.Entry<GameButton, Pair<Integer, Integer>> entry : CONTROLLER.getModel().getCoord().entrySet()) {

            if (entry.getValue() == CONTROLLER.getModel().getCoord().values().stream()
                    .filter(coord -> coord.right == rand).filter(coord -> coord.left == row).findFirst().get()) {
                entry.getKey().setBackground(Utility.generateRandomColor());
                setButtonStart(entry.getValue().left == ROW - 2, entry.getKey());
            }
        }
    }

    private void setButtonStart(final boolean condizion, final JButton start) {
        if (condizion) {
            final String str = "START!";
            start.setText(str);
            start.addActionListener(e -> {
                CONTROLLER.getTime().start();
            });
        }
    }

    /**
     * 
     * @return label time
     */
    public static JLabel getTimeLabel() {
        return timeLabel;
    }

}
