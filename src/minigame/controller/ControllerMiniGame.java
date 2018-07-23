package minigame.controller;

import java.util.Iterator;
import org.apache.commons.lang3.Pair;

import minigame.model.GameState;
import minigame.model.GameTable;
import minigame.model.GameTableImpl;
import minigame.model.TimeImpl;
import minigame.model.Score;
import minigame.model.ScoreImpl;
import minigame.model.Time;
import minigame.view.ViewGame;
import minigame.view.ViewPause;
import minigame.view.DialogWindows.GameOver;
import minigame.view.DialogWindows.MiniTutorial;

/**
 * 
 * @author maric
 *
 */
public final class ControllerMiniGame implements Controller {

	/**
	 * 
	 */
	private static GameState gameState = GameState.NULL;
	private static Time time = new TimeImpl();
	private static Score score = new ScoreImpl();
	private static GameTable gameTable = new GameTableImpl();
	private static ViewGame actualGame = null;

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
	 * @return View Start
	 */
	@Override
	public MiniTutorial createMiniTutorial() {
		return new MiniTutorial();
	}

	/**
	 * @return View GameOver
	 */
	@Override
	public GameOver createViewGameOver() {
		return new GameOver(this.createViewGame());
	}

	/**
	 * 
	 * @return View Pause
	 */
	@Override
	public ViewPause createViewPause() {
		return new ViewPause();
	}

	/**
	 * 
	 * @return View Game
	 */
	@Override
	public ViewGame createViewGame() {
		if (!this.isInUseViewGame()) {
			actualGame = new ViewGame();
		}
		return actualGame;
	}

	private boolean isInUseViewGame() {
		return actualGame != null;
	}
	
	/**
	 * 
	 */
	@Override
	public void closeGame() {
		actualGame.dispose();
		actualGame = null;
		this.setGameState(GameState.NULL);
		score = new ScoreImpl();
		gameTable = new GameTableImpl();
		time = new TimeImpl();
	}

	@Override
	public void startGame() {

		this.setGameState(GameState.STARTED);
		time.start();

		checkGameState();
	}

	@Override
	public void endGame() {

		this.setGameState(GameState.FINISHED);
		checkGameState();

		time.stopTimer();
		this.createViewGameOver();
	}

	@Override
	public void pauseGame() {

		if (gameState.equals(GameState.STARTED)) {
			time.stopTimer();
		}
		this.setGameState(GameState.PAUSE);
		this.createViewPause().display();

		checkGameState();
	}

	@Override
	public void resumeGame() {

		if (time.isTimeGame()) {
			time = time.restart();
			time.start();
			this.setGameState(GameState.STARTED);
		} else if (time.isTimeStart()) {
			this.setGameState(GameState.NULL);
		} else {
			this.createViewGameOver();
			this.setGameState(GameState.FINISHED);
		}

		checkGameState();
	}

	private void setGameState(final GameState state) {
		gameState = state;
	}

	@Override
	public void reset() {

		this.closeGame();
		this.createViewGame().display();
	}

	/**
	 * 
	 */
	@Override
	public GameTable getGameTable() {
		return gameTable;
	}

	/**
	 * 
	 */
	@Override
	public Time getTime() {
		return time;
	}
	
	/**
	 * 
	 */
	@Override
	public Score getScore() {
		return score;
	}

	/**
	 * 
	 */
	@Override
	public void move() {
		final Iterator<Pair<Integer, Integer>> it = gameTable.move().iterator();
		actualGame.getButtons().forEach(b -> b.setCoord(it.next()));
	}
	
	/**
	 * 
	 * @param sec
	 */
	@Override
	public void updateTimeGui(final int sec) {
		if (this.isInUseViewGame()) {
			this.update(() -> actualGame.setTime(sec));
		}
	}
	
	private void update(final Runnable run) {
		javax.swing.SwingUtilities.invokeLater(run);
	}

	// DEBUGGING
	/**
	 * 
	 */
	@Override
	public String toString() {
		return "GameState: " + gameState + ", Time: " + time.getSeconds() + ", Score : " + score.getScore();
	}

	private static void checkGameState() {
		Controller.log("Game State: " + gameState);
	}
}

