package minigame.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.apache.commons.lang3.Pair;

import minigame.controller.ControllerMini;
import minigame.controller.ControllerMiniGame;
import minigame.main.MiniGame;
import minigame.utility.Utility;
import minigame.view.component.GameButton;
import minigame.view.component.PauseButton;
import minigame.view.component.TimeProgress;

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
	private static final double RATE_WIDTH = 850.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.getWidth();
	private static final double RATE_HEIGHT = 850.0 / FrameDefault.DIMENSION_DEFAULT_SCREEN.getHeight();
	private static final double RATE_HEIGHT_GAME = 800.0 / 850.0;
	private final int heightPanelGame = (int) (this.getHeight() * RATE_HEIGHT_GAME);

	private static final ControllerMini CONTROLLER = MiniGame.getControllerMiniGame();

	private static final String TITLEFRAME = "MiniGame";
	private final Pair<Integer, Integer> dimensionGame = CONTROLLER.getGameTable().getDimensionGamew();

	private final JPanel panelGame = new JPanel(new GridLayout(dimensionGame.left, dimensionGame.right));
	private final TimeProgress progressTime = ControllerMiniGame.getFactoryComponent()
			.createTimeProgress(this.getWidth() / 4);
	private final JLabel scoreLabel = new JLabel(CONTROLLER.getScore().textScore());
	private static PauseButton pauseButton;
	private final List<GameButton> buttons = new ArrayList<>();

	/**
	 * 
	 */
	public ViewGame() {
		super(RATE_WIDTH, RATE_HEIGHT);
		super.setTitle(TITLEFRAME);
		this.setPanelState();
		this.setPanelGame();
		this.setWorldGame();
	}

	private void setPanelState() {
		// Panello State
		final JPanel panelNorth = new JPanel(new GridLayout(1, 3, 5, 0));
		panelNorth.setBackground(Color.LIGHT_GRAY);
		panelNorth.setSize(new Dimension(this.getWidth(), this.getHeight() - heightPanelGame));
		this.getContentPane().add(panelNorth, BorderLayout.NORTH);

		pauseButton = ControllerMiniGame.getFactoryComponent().createPauseButton(panelNorth.getBackground());
		this.addInPanel(panelNorth, pauseButton, BorderLayout.WEST, new BorderLayout());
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

	private void setWorldGame() {
		ControllerMini.log("Set WorldGame ...");
		for (int i = 0; i < dimensionGame.left; i++) {
			for (int j = 0; j < dimensionGame.right; j++) {
				final Pair<Integer, Integer> p = Pair.of(i, j);
				final GameButton button = new GameButton(p);
				this.buttons.add(button);
				this.panelGame.add(button);
				CONTROLLER.getGameTable().add(p);
			}
			if (i != dimensionGame.left - 1) {
				this.paintRandomButton(i);
			}
		}
		ControllerMini.log(CONTROLLER.toString());
	}

	private void paintRandomButton(final int i) {
		final GameButton b = getGameButton(Pair.of(i, Utility.generateRandom(dimensionGame.right, false).intValue()));
		b.setBackground(Utility.generateRandomColor());
		b.setIcon();
		if (i == CONTROLLER.getGameTable().getInitialRow()) {
			b.setTextStart();
		}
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
		ControllerMini.log("Repaint ...");
		this.scoreLabel.setText(CONTROLLER.getScore().textScore());
		this.repaint(this.getListGameButton(0));
		this.panelGame.removeAll();

		for (int i = 0; i < dimensionGame.left; i++) {
			for (int j = 0; j < dimensionGame.right; j++) {
				final GameButton bt = getGameButton(Pair.of(i, j));
				this.panelGame.add(bt);
				if (bt.isGameButtonStart()) {
					bt.setText("");
				}
			}
		}
		this.disableLastRow();
		this.getContentPane().add(this.panelGame);
	}

	private void repaint(final List<GameButton> list) {
		list.forEach(GameButton::reset);

		final GameButton but = list.get(Utility.generateRandom(dimensionGame.right, false).intValue());
		if (CONTROLLER.getTime().isTimeToAddTime()) {
			but.setAsButtonTime(true);
		}
		but.setIcon();
		but.setBackground(Utility.generateRandomColor());
	}

	private GameButton getGameButton(final Pair<Integer, Integer> coord) {
		return this.buttons.stream().filter(e -> e.getCoord().equals(coord)).findFirst().get();
	}

	private List<GameButton> getListGameButton(final int row) {
		return this.buttons.stream().filter(e -> e.getCoord().left == row).collect(Collectors.toList());
	}

	private void disableLastRow() {
		this.buttons.stream().filter(e -> e.getCoord().left == dimensionGame.left - 1).forEach(e -> e.setEnabled(false));
	}
	
	/**
	 * @param sec
	 */
	public void setTime(final int sec) {
		progressTime.setValue(sec);
		progressTime.setString(String.valueOf(sec));
	}

	@Override
	protected void setEvent() {
	}
}

