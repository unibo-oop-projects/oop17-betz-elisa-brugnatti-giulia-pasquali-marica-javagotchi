package javagotchi.view.minigame.mainview;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import org.apache.commons.lang3.Pair;

import javagotchi.controller.minigame.main.MiniGame;
import javagotchi.model.minigame.Time;
import javagotchi.view.minigame.AbstractFrameDefault;
import javagotchi.view.minigame.component.Components;
import javagotchi.view.minigame.component.GameButton;

/**
 * 
 * @author marica
 *
 */
public final class MiniGameViewImpl extends AbstractFrameDefault implements MiniGameView {

    private static final long serialVersionUID = 7089303176083988074L;
    private static final int WIDTH = 850;
    private static final int HEIGHT = 850;

    private static final String TITLEFRAME = "MiniGame";
    private static final Pair<Integer, Integer> DIMENSIONGAME = MiniGame.getFactoryController().getControllerMiniGame()
            .getModel().getGameTable().getDimensionGame();

    private final JPanel panelGame = new JPanel(new GridLayout(DIMENSIONGAME.left, DIMENSIONGAME.right));
    private final JProgressBar progressTime = Components.createTimeProgress(this.getWidth() / 4);
    private final JLabel scoreLabel = new JLabel(
            MiniGame.getFactoryController().getControllerMiniGame().getModel().getScore().getStringScore());
    private final JButton pauseButton = Components.createPauseButton();
    private final List<GameButton> buttons = new ArrayList<>();

    /**
     * Constructor for ViewMiniGame.
     */
    public MiniGameViewImpl() {
        super(WIDTH, HEIGHT);
        this.startSetting();
        this.setGameView();
    }

    /**
     * Constructor for ViewMiniGame.
     * 
     * @param list
     *            {@link MiniGameViewImpl#buttons} is a list of previous game.
     */
    public MiniGameViewImpl(final List<GameButton> list) {
        super(WIDTH, HEIGHT);
        this.startSetting();
        list.sort((x, y) -> x.getCoord().left - y.getCoord().left);
        this.buttons.addAll(list);
        this.reSetGameView();
    }

    private void startSetting() {
        super.setTitle(TITLEFRAME);
        this.setPanelState();
        this.getContentPane().add(panelGame);
    }

    private void setGameView() {
        for (int r = 0; r < DIMENSIONGAME.left; r++) {
            for (int c = 0; c < DIMENSIONGAME.right; c++) {
                final Pair<Integer, Integer> p = Pair.of(r, c);
                final GameButton but = Components.createGameButton(Pair.of(r, c));
                this.buttons.add(but);
                this.panelGame.add(but);
                MiniGame.getFactoryController().getControllerMiniGame().getModel().getGameTable().add(p);
            }
            if (r != DIMENSIONGAME.left - 1) {
                this.paintRandomRow(r);
            }
        }
        this.disableLastRow();
    }

    private void reSetGameView() {
        for (int r = 0; r < DIMENSIONGAME.left; r++) {
            for (int c = 0; c < DIMENSIONGAME.right; c++) {
                final Pair<Integer, Integer> p = Pair.of(r, c);
                final GameButton but = getGameButton(p);
                this.panelGame.add(but);
                MiniGame.getFactoryController().getControllerMiniGame().getModel().getGameTable().add(p);
            }
        }
    }

    private void setPanelState() {
        final JPanel panelNorth = new JPanel(new GridLayout(1, 3, 5, 0));
        panelNorth.setBackground(Color.LIGHT_GRAY);
        this.getContentPane().add(panelNorth, BorderLayout.NORTH);

        this.addInPanel(panelNorth, pauseButton, BorderLayout.WEST, new FlowLayout());
        final FlowLayout layout = new FlowLayout(FlowLayout.CENTER, 0, 20);
        this.addInPanel(panelNorth, progressTime, BorderLayout.CENTER, layout);
        this.addInPanel(panelNorth, scoreLabel, BorderLayout.EAST, layout);
    }

    private void addInPanel(final JPanel panel, final JComponent comp, final Object layoutPosition,
            final LayoutManager layout) {
        final JPanel pane = new JPanel(layout);
        pane.setBackground(panel.getBackground());
        pane.add(comp, BorderLayout.CENTER);
        panel.add(pane, layoutPosition);
    }

    private void disableLastRow() {
        this.buttons.stream().filter(e -> e.getCoord().left == DIMENSIONGAME.left - 1).forEach(e -> {
            if (e.isEnabled()) {
                e.setEnabled(false);
            }
        });
    }

    private GameButton getGameButton(final Pair<Integer, Integer> pair) {
        return this.buttons.stream().filter(e -> e.getCoord().equals(pair)).findFirst().get();
    }

    private List<GameButton> getListGameButton(final int row) {
        return this.buttons.stream().filter(e -> e.getCoord().left == row).collect(Collectors.toList());
    }

    private void paintRandomRow(final int row) {
        this.getListGameButton(row).forEach(GameButton::reset);
        final GameButton b = getRandomGameButton(row);
        if (row == MiniGame.getFactoryController().getControllerMiniGame().getModel().getGameTable().getInitialRow()) {
            b.setTextStart();
        } else if (this.isTimeToAddTime()) {
            b.setAsButtonTime();
        }
        b.setBackground(generateRandomColor());
        b.setIcon();
    }

    private GameButton getRandomGameButton(final int row) {
        return getGameButton(Pair.of(row, generateRandom(DIMENSIONGAME.right).intValue()));
    }

    private boolean isTimeToAddTime() {
        return new Random().nextInt(Time.TIME_START - 1) + 1 == MiniGame.getFactoryController().getControllerMiniGame()
                .getModel().getTime().getSeconds();
    }

    private static Color generateRandomColor() {
        final float red = generateRandom(null).floatValue();
        final float green = generateRandom(null).floatValue();
        final float blue = generateRandom(null).floatValue();
        Color colour = new Color(red, green, blue).brighter();
        while (colour.equals(Color.WHITE)) {
            colour = generateRandomColor();
        }
        return colour;
    }

    private static Number generateRandom(final Integer max) {
        return max == null ? new Random().nextFloat() : new Random().nextInt(max.intValue());
    }

    @Override
    public void repaintGameView() {
        this.paintRandomRow(0);
        for (int r = 0; r < DIMENSIONGAME.left; r++) {
            for (int c = 0; c < DIMENSIONGAME.right; c++) {
                final Pair<Integer, Integer> p = Pair.of(r, c);
                final GameButton bt = getGameButton(p);
                // setTextButton(bt, p);
                this.panelGame.add(bt);
                if (bt.isGameButtonStart()) {
                    bt.setText("");
                }
            }
        }
        this.disableLastRow();
    }

    @Override
    public List<GameButton> getButtons() {
        return buttons;
    }

    @Override
    public void setTime(final int sec) {
        progressTime.setValue(sec);
        progressTime.setString(String.valueOf(sec));
    }

    @Override
    public void setScore(final String score) {
        this.scoreLabel.setText(score);
    }

    @Override
    public void reActive(final boolean cond) {
        this.pauseButton.setEnabled(cond);
        this.buttons.stream().filter(b -> b.getCoord().left.intValue() != DIMENSIONGAME.left - 1)
                .forEach(b -> b.setEnabled(cond));
        this.setFocusableWindowState(cond);
    }

    @Override
    protected void setEvent() {
    }

}
