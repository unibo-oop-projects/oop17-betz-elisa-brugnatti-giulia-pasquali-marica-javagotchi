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

<<<<<<< HEAD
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
     * @param button
     *            game
     * @param coord
     *            coordinate of game button
     */
    public void addCoord(final GameButton button, final Pair<Integer, Integer> coord) {
        model.getCoord().put(button, coord);
    }

    /**
     * 
     * @return model
     */
    public Model getModel() {
        return this.model;
    }

    /**
     * 
     * @return View Start
     */
    public MiniTutorial createMiniTutorial() {
        return  FactoryView.createMiniTutorial();
    }

    /**
     * 
     * @return View Game
     */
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
    public ViewGame getGame() {
        return actualGame;
    }

    /**
     * @return View GameOver
     */
    public GameOver createViewGameOver() {
        return FactoryView.createViewGameOver();
    }

    /**
     * 
     * @return View Pause
     */
    public ViewPause createViewPause() {
        return  FactoryView.createViewPause();
    }

    /**
     * 
     * @param gamestate
     *            actual state of game
     */
    public void setGameState(final GameState gamestate) {
        gameState = gamestate;
    }

    /**
     * 
     * @return state of game
     */
    public GameState getGameState() {
        return this.gameState;
    }

    @Override
    public int getscore() {
        // TODO Auto-generated method stub
        return 0;
    }

    /**
     * 
     * @param seconds
     *            time
     */
    public void setTimeLabel(final int seconds) {
        ViewGame.getTimeLabel().setText(TIMELAB + seconds);
    }

    /**
     * 
     * @return time 
     */
    public Time getTime() {
        return time;
    }

    /**
     * 
     * @param time 
     */
    public void setTime(final Time time) {
        ControllerMiniGame.time = time;
    }

    /**
     * 
     * @return time start
     */
    public int getTimeStart() {
        return TIME_START;
    }
}
=======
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
	 * @return model
	 */
	@Override
	public Model getModel() {
		return model;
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
	 * @param seconds
	 *            time
	 */
	@Override
	public void setTimeLabel(final int seconds) {
		this.getGame().getTimeLabel().setText(TIMELAB + seconds);
	}

	/**
	 * 
	 * @return time
	 */
	@Override
	public Time getTime() {
		return time;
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
	public String getTimelab() {
		return TIMELAB + this.getTime().getSeconds();
	}

	/**
	 * 
	 */
	@Override
	public String getScorelab() {
		return SCORELAB + this.getScore();
	}

	/**
	 * 
	 */
	@Override
	public boolean isGameStart() {
		return this.gameState.equals(GameState.STARTED);
	}

	
	@Override 
	public String toString() {
		return "GameState: " + this.gameState + ", Time: " + this.getTime().getSeconds() + ", Score : " + ControllerMiniGame.model.getScore(); 
	}
}
>>>>>>> minigame
