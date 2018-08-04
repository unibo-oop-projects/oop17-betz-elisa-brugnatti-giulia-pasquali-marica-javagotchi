package minigame.controller;

import java.util.Iterator;

import javax.swing.SwingUtilities;

import org.apache.commons.lang3.Pair;

import minigame.main.MiniGame;
import minigame.model.FactoryModel;
import minigame.model.FactoryModelImpl;
import minigame.model.GameState;
import minigame.model.GameTable;
import minigame.model.Score;
import minigame.model.Time;
import minigame.view.FactoryView;
import minigame.view.FactoryViewImpl;
import minigame.view.MenuMiniGame;
import minigame.view.ViewGame;
import minigame.view.component.FactoryComponent;
import minigame.view.component.FactoryComponentImpl;

/**
 * 
 * @author maric
 *
 */
public final class ControllerMiniGame implements ControllerMini {

	/**
	 * 
	 */
	private static MiniGame minigame;
	private MenuMiniGame menu;
	private static final FactoryComponent FACTORYCOMPONENT = new FactoryComponentImpl();
	private static final FactoryView FACTORYVIEW = new FactoryViewImpl();
	private static final FactoryModel FACTORYMODEL = new FactoryModelImpl();

	private static GameState gameState = GameState.NULL;
	private static Time time = FACTORYMODEL.createTime();
	private static Score score = FACTORYMODEL.createScore();
	private static GameTable gameTable = FACTORYMODEL.createGameTable();
	private static ViewGame actualGame;

	private static class LazyController {
		private static final ControllerMiniGame CONTROLLER = new ControllerMiniGame();
	}

	private ControllerMiniGame() {
	}

	/**
	 * 
	 * @return Controller instance
	 */
	public static ControllerMiniGame getInstance() {
		return LazyController.CONTROLLER;
	}

	/**
	 * 
	 * @return FactoryComponent
	 */
	public static FactoryComponent getFactoryComponent() {
		return FACTORYCOMPONENT;
	}

	/**
	 * 
	 * @return FactoryComponent
	 */
	public static FactoryView getFactoryView() {
		return FACTORYVIEW;
	}

	/**
	 * 
	 * @return FactoryModel
	 */
	public static FactoryModel getFactoryModel() {
		return FACTORYMODEL;
	}

	@Override
	public MiniGame getMiniGame() {
		return minigame;
	}

	@Override
	public void setMiniGame(final MiniGame mini) {
		minigame = mini;
	}

	@Override
	public ViewGame getViewGame() {
		if (!this.isInUseViewGame()) {
			actualGame = FACTORYVIEW.createViewGame();
		}
		return actualGame;
	}

	private boolean isInUseViewGame() {
		return actualGame != null;
	}

	@Override
	public void startGame() {
		this.setGameState(GameState.STARTED);
		time.start();

		checkGameState();
	}

	@Override
	public void pauseGame() {
		if (gameState.equals(GameState.STARTED)) {
			time.stopTimer();
		}
		this.setGameState(GameState.PAUSE);
		FACTORYVIEW.createViewPause().display();

		checkGameState();
	}

	@Override
	public void resumeGame() {
		actualGame.setEnabled(true);

		if (time.isTimeGame()) {
			this.setTime(time.restart());
			time.start();
			this.setGameState(GameState.STARTED);
		} else if (time.isTimeStart()) {
			this.setGameState(GameState.NULL);
		} else {
			FACTORYVIEW.createViewGameOver();
			this.setGameState(GameState.OVER);
		}

		checkGameState();
	}

	@Override
	public void endGame() {
		this.setGameState(GameState.OVER);
		checkGameState();

		time.stopTimer();
		FACTORYVIEW.createViewGameOver();
	}

	@Override
	public void reset() {
		this.closeGame();
		this.getViewGame().display();
	}

	private void closeGame() {
		actualGame.dispose();
		actualGame = null;
		this.setGameState(GameState.NULL);
		score = FACTORYMODEL.createScore();
		gameTable = FACTORYMODEL.createGameTable();
		time = FACTORYMODEL.createTime();
	}

	@Override
	public GameTable getGameTable() {
		return gameTable;
	}

	@Override
	public Time getTime() {
		return time;
	}

	
	private void setTime(final Time t) {
		time = t;
	}

	@Override
	public Score getScore() {
		return score;
	}

	@Override
	public GameState getGameState() {
		return gameState;
	}

	@Override
	public void setGameState(final GameState state) {
		gameState = state;
	}

	@Override
	public void move() {
		final Iterator<Pair<Integer, Integer>> it = gameTable.move().iterator();
		actualGame.getButtons().forEach(b -> b.setCoord(it.next()));
	}


	@Override
	public void updateTimeGui(final int sec) {
		if (this.isInUseViewGame()) {
			SwingUtilities.invokeLater(() -> actualGame.setTime(sec));
		}
	}


	// DEBUGGING
	@Override
	public String toString() {
		return "GameState: " + gameState + ", Time: " + time.getSeconds() + ", Score : " + score.getScore();
	}

	private static void checkGameState() {
		ControllerMini.log("Game State: " + gameState);
	}


	@Override
	public MenuMiniGame getMenu() {

		if (menu == null) {
			menu = FACTORYVIEW.createMenu();
		}
		return menu;

	}

}

