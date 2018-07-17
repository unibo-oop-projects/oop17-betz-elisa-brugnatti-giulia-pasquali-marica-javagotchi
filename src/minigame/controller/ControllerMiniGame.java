package minigame.controller;

import org.apache.commons.lang3.Pair;

import minigame.model.GameState;
import minigame.model.Model;
import minigame.model.ModelImpl;
import minigame.model.MyTimer;
import minigame.model.Time;
import minigame.view.FactoryView;
import minigame.view.ViewGame;
import minigame.view.ViewPause;
import minigame.view.DialogWindows.GameOver;
import minigame.view.DialogWindows.MiniTutorial;
import minigame.view.component.GameButton;

/**
 * 
 * @author maric
 *
 */
public final class ControllerMiniGame implements Controller {

	private static final String TIMELAB = "Time: ";
	private static final String SCORELAB = "Score: ";
	private static final int TIME_START = 5;
	private static final int SCORE_INITIAL = 0;
	private GameState gameState = GameState.NULL;

	private static Model model = new ModelImpl(SCORE_INITIAL);
	private static Time time = new MyTimer(TIME_START);
	private ViewGame actualGame = null;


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
		return FactoryView.createMiniTutorial();
	}

	/**
	 * 
	 * @return View Game
	 */
	@Override
	public ViewGame createViewGame() {
		if (isNotInUse(actualGame)) {
			actualGame = FactoryView.createViewGame();
		}
		return actualGame;
	}

	private boolean isNotInUse(final ViewGame game) {
		return game == null;
	}

	/**
	 * 
	 * @return actualGame
	 */
	@Override
	public ViewGame getGame() {
		return actualGame;
	}

	/**
	 * 
	 */
	@Override
	public void closeGame() {
		this.gameState = GameState.NULL;
		actualGame.dispose();
		actualGame = null;
		model = new ModelImpl(SCORE_INITIAL);
		time = new MyTimer(TIME_START);
	}

	/**
	 * @return View GameOver
	 */
	@Override
	public GameOver createViewGameOver() {
		return FactoryView.createViewGameOver();
	}

	/**
	 * 
	 * @return View Pause
	 */
	@Override
	public ViewPause createViewPause() {
		return FactoryView.createViewPause();
	}

	/**
	 * 
	 * @return model
	 */
	@Override
	public Model getModel() {
		return model;
	}
	

	@Override
	public int getRow() {
		return model.getRow();
	}

	@Override
	public int getCol() {
		return model.getCol();
	}

	/**
	 * 
	 * @param button
	 *            game
	 * @param coord
	 *            coordinate of game button
	 */
	@Override
	public void addCoord(final GameButton button, final Pair<Integer, Integer> coord) {
		model.getCoord().put(button, coord);
	}

	/**
	 * 
	 * @param gamestate
	 *            actual state of game
	 */
	@Override
	public void setGameState(final GameState gamestate) {
		gameState = gamestate;
	}

	/**
	 * 
	 * @return state of game
	 */
	@Override
	public GameState getGameState() {
		return this.gameState;
	}

	/**
	 * 
	 */
	@Override
	public void setTimeLabel() {
		this.actualGame.setTimeLabel(this.getTimelab());
	}

	/**
	 * 
	 */
	@Override
	public void stopTimer() {
		time.stopTimer();
	}

	/**
	 * 
	 */
	@Override
	public void startTimer() {
		time.start();
	}

	/**
	 * 
	 */
	@Override
	public void restartTimer() {
		time.restart(time.getSeconds()).start();
	}

	/**
	 * 
	 * @param time
	 */
	@Override
	public void setTime(final Time time) {
		ControllerMiniGame.time = time;
	}

	/**
	 * 
	 * @return time start
	 */
	@Override
	public int getTimeStart() {
		return TIME_START;
	}

	/**
	 * 
	 */
	@Override
	public int getScoreStart() {
		return SCORE_INITIAL;
	}

	/**
	 *
	 */
	@Override
	public void setScore() {
		this.getModel().setScore();
	}

	/**
	 * 
	 */
	@Override
	public int getScore() {
		return this.getModel().getScore();
	}

	/**
	 * 
	 */
	@Override
	public void restartTimerIfGameisStart() {
		if (this.isGameStart()) {
			this.restartTimer();
		}
	}

	private boolean isGameStart() {
		return this.gameState.equals(GameState.STARTED);
	}

	/**
	 * 
	 */
	@Override
	public String getTimelab() {
		return TIMELAB + time.getSeconds();
	}

	/**
	 * 
	 */
	@Override
	public String getScorelab() {
		return SCORELAB + model.getScore();
	}

	/**
	 * 
	 */
	@Override
	public String toString() {
		return "GameState: " + this.gameState + ", Time: " + time.getSeconds() + ", Score : "
				+ ControllerMiniGame.model.getScore();
	}
<<<<<<< HEAD
}

=======

}
>>>>>>> minigame
