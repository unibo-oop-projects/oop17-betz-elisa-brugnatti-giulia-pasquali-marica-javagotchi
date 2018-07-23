package minigame.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.apache.commons.lang3.Pair;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;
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
    private final int row = CONTROLLER.getModel().getRow();
    private final int col = CONTROLLER.getModel().getCol();

    private static final String START = "START!";
    private JLabel timeLabel;
    private JLabel scoreLabel;

    private final JPanel panelGame = new JPanel(new GridLayout(row, col));
    private List<GameButton> buttons;

    /**
     * 
     */
    public ViewGame() {
        super(RATE_WIDTH, RATE_HEIGHT);

        setPanels();
        setWorldGame();
    }

    /**
     * 
     */
    private void setPanels() {
        Controller.log("Set Panels ...");
        // panello State
        final JPanel panelNorth = new JPanel(new GridLayout(1, 3, 100, 100));
        panelNorth.setMinimumSize(new Dimension(this.getWidth(), this.getHeight() - heightPanelGame));

        final JButton pause = new JButton("Pause");

        panelNorth.add(pause);
        timeLabel = new JLabel(CONTROLLER.getTimelab());
        scoreLabel = new JLabel(CONTROLLER.getScorelab());
        panelNorth.add(timeLabel);
        panelNorth.add(scoreLabel);
        this.getContentPane().add(panelNorth, BorderLayout.NORTH);

        // Panello Game
        panelGame.setSize(new Dimension(this.getWidth(), heightPanelGame));

        pause.addActionListener(e -> {
            Controller.log("Click Pause ...");
            CONTROLLER.pauseGame();
        });

        this.getContentPane().add(panelGame);
    }

    private void setWorldGame() {
        Controller.log("Set WorldGame ...");
        buttons = new ArrayList<>();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                final Pair<Integer, Integer> p = Pair.of(i, j);
                final GameButton button = new GameButton(p);
                this.buttons.add(button);
                this.panelGame.add(button);
                CONTROLLER.add(p);
            }
            this.paintRandomButton(i);
        }
        Controller.log(CONTROLLER.toString());
    }

    private void paintRandomButton(final int i) {
        if (i != row - 1) {
            final GameButton b = getGameButton(Pair.of(i, Utility.generateRandom(col, false).intValue()));
            b.setBackground(Utility.generateRandomColor());
            if (i == CONTROLLER.getModel().getInitialRow()) {
                b.setText(START);
            }
        }
    }

    /**
     * @param text
     */
    public void setTimeLabel(final String text) {
        timeLabel.setText(text);
    }

    /**
     * @param text
     */
    public void setScoreLabel(final String text) {
        scoreLabel.setText(text);
    }

    /**
     * 
     * @return list of button
     */
    public List<GameButton> getButtons() {
        return buttons;
    }

    /**
     * 
     */
    public void setWorld() {
        Controller.log("Repaint ...");
        this.setScoreLabel(CONTROLLER.getScorelab());
        this.repaint(getListGameButton(0));
        this.panelGame.removeAll();

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                final GameButton bt = getGameButton(Pair.of(i, j));
                this.panelGame.add(bt);
                if (bt.getText() == START) {
                    bt.setText("");
                }
            }
        }
        this.disableLastRow();
        this.getContentPane().add(this.panelGame);
    }

    private void repaint(final List<GameButton> list) {
        list.forEach(b -> b.setBackground(Color.WHITE));
        list.get(Utility.generateRandom(col, false).intValue()).setBackground(Utility.generateRandomColor());
        list.forEach(b -> b.setEnabled(true));
    }

    private GameButton getGameButton(final Pair<Integer, Integer> coord) {
        return this.buttons.stream().filter(e -> e.getCoord().equals(coord)).findFirst().get();
    }

    private List<GameButton> getListGameButton(final int row) {
        return this.buttons.stream().filter(e -> e.getCoord().left == row).collect(Collectors.toList());
    }

    private void disableLastRow() {
        this.buttons.stream().filter(e -> e.getCoord().left == row - 1).forEach(e -> e.setEnabled(false));
    }
}
