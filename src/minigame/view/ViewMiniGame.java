package minigame.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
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

import minigame.main.MiniGame;
import minigame.model.Time;
import minigame.utility.Utility;
import minigame.view.component.Components;
import minigame.view.component.GameButton;

/**
 * 
 * @author marica
 *
 */
public final class ViewMiniGame extends FrameDefault implements ViewMiniGameInterface {

    private static final long serialVersionUID = 7089303176083988074L;
    private static final int WIDTH = 850;
    private static final int HEIGHT = 850;
    private static final double HEIGHT_GAME = 800.0 / HEIGHT;
    private final int heightPanelGame = (int) (this.getHeight() * HEIGHT_GAME);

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
     * 
     * @param list
     *            {@link ViewMiniGame#buttons}. If it is null, game view is start
     *            step, otherwise the game has just started.
     */
    public ViewMiniGame(final List<GameButton> list) {
        super(WIDTH, HEIGHT);
        if (isGameSalved(list)) {
            list.sort((b1, b2) -> b1.getCoord().left - b2.getCoord().left);
            this.buttons.addAll(list);
        }
        this.startSetting(list);
    }

    private boolean isGameSalved(final List<GameButton> list) {
        return list != null;
    }

    private void startSetting(final List<GameButton> list) {
        super.setTitle(TITLEFRAME);
        this.setPanelState();
        this.setPanelGame();
        this.setEvent();
        this.setGameView(list);
    }

    private void setPanelState() {
        // Panello State
        final JPanel panelNorth = new JPanel(new GridLayout(1, 3, 5, 0));
        panelNorth.setBackground(Color.LIGHT_GRAY);
        panelNorth.setSize(new Dimension(this.getWidth(), this.getHeight() - heightPanelGame));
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

    private void setPanelGame() {
        // Panello Game
        panelGame.setSize(new Dimension(this.getWidth(), heightPanelGame));
        this.getContentPane().add(panelGame);
    }

    private void setGameView(final List<GameButton> list) {
        for (int i = 0; i < DIMENSIONGAME.left; i++) {
            for (int j = 0; j < DIMENSIONGAME.right; j++) {
                final Pair<Integer, Integer> p = Pair.of(i, j);
                GameButton but;
                if (isGameSalved(list)) {
                    but = getGameButton(p);
                } else {
                    but = Components.createGameButton(p);
                    this.buttons.add(but);
                }
                // setTextButton(but, Pair.of(i, j));
                this.panelGame.add(but);
                MiniGame.getFactoryController().getControllerMiniGame().getModel().getGameTable().add(Pair.of(i, j));
            }
            if (!isGameSalved(list) && i != DIMENSIONGAME.left - 1) {
                this.paintRandomRow(i);
            }
        }
        if (!isGameSalved(list)) {
            this.disableLastRow();
        }
    }

    private void disableLastRow() {
        this.buttons.stream().filter(e -> e.getCoord().left == DIMENSIONGAME.left - 1)
                .forEach(e -> e.setEnabled(false));
    }

    private GameButton getGameButton(final Pair<Integer, Integer> pair) {
        return this.buttons.stream().filter(e -> e.getCoord().equals(pair)).findFirst().get();
    }

    private List<GameButton> getListGameButton(final int row) {
        return this.buttons.stream().filter(e -> e.getCoord().left == row).collect(Collectors.toList());
    }

    private void paintRandomRow(final int i) {
        this.getListGameButton(i).forEach(GameButton::reset);
        final GameButton b = getRandomGameButton(i);
        if (i == MiniGame.getFactoryController().getControllerMiniGame().getModel().getGameTable().getInitialRow()) {
            b.setTextStart();
        } else if (this.isTimeToAddTime()) {
            b.setAsButtonTime();
        }
        b.setBackground(generateRandomColor());
        b.setIcon();
    }

    private GameButton getRandomGameButton(final int row) {
        return getGameButton(Pair.of(row, generateRandom(DIMENSIONGAME.right, false).intValue()));
    }

    private boolean isTimeToAddTime() {
        return new Random().nextInt(Time.TIME_START - 1) + 1 == MiniGame.getFactoryController().getControllerMiniGame()
                .getModel().getTime().getSeconds();
    }

    private static Color generateRandomColor() {
        final int nothing = -1;
        final float red = generateRandom(nothing, true).floatValue();
        final float green = generateRandom(nothing, true).floatValue();
        final float blue = generateRandom(nothing, true).floatValue();
        Color colour = new Color(red, green, blue).brighter();
        while (colour.equals(Color.WHITE)) {
            colour = generateRandomColor();
        }
        return colour;
    }

    private static Number generateRandom(final int max, final boolean isFloatNum) {
        return isFloatNum ? new Random().nextFloat() : new Random().nextInt(max);
    }

    @Override
    public void repaintGameView() {
        Utility.log("Move ...");
        this.paintRandomRow(0);

        for (int i = 0; i < DIMENSIONGAME.left; i++) {
            for (int j = 0; j < DIMENSIONGAME.right; j++) {
                final Pair<Integer, Integer> p = Pair.of(i, j);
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

    @SuppressWarnings("unused")
    private void setTextButton(final GameButton b, final Pair<Integer, Integer> point) {
        b.setText(String.valueOf(point));
    }
}
