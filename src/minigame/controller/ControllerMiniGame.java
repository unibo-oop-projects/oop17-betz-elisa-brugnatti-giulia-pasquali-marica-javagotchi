package minigame.controller;

import java.util.Iterator;
import java.util.List;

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

    /**
     * 
     */
    private static final String TIMELAB = "Time: ";
    private static final String SCORELAB = "Score: ";
    private static GameState gameState = GameState.NULL;

    private static Time time = new MyTimer();
    private Model model = new ModelImpl();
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
     */
    @Override
    public void closeGame() {
        actualGame.dispose();
        actualGame = null;
        this.setGameState(GameState.NULL);
        model = new ModelImpl();
        time = new MyTimer();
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

    @Override
    public void startGame() {
        Controller.log("Start Game ...");

        this.setGameState(GameState.STARTED);
        time.start();

        checkGameState();
    }

    @Override
    public void endGame() {
        Controller.log("End Game ...");

        this.setGameState(GameState.FINISHED);
        time.stopTimer();
        this.createViewGameOver();

        checkGameState();
    }

    @Override
    public void pauseGame() {
        Controller.log("Pause Game ...");

        if (gameState.equals(GameState.STARTED)) {
            time.stopTimer();
        }
        this.setGameState(GameState.PAUSE);
        this.createViewPause().display();

        checkGameState();
    }

    @Override
    public void resumeGame() {
        Controller.log("Resume Game ...");

        if (time.isTimeGame()) {
            time.restart(time.getSeconds()).start();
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
        Controller.log("Reset Game ...");

        this.closeGame();
        this.createViewGame().display();
    }

    /**
     * 
     */
    @Override
    public Model getModel() {
        return model;
    }

    /**
     * 
     * @param p
     */
    @Override
    public void add(final Pair<Integer, Integer> p) {
        model.getCoords().add(p);
    }

    /**
     * 
     */
    @Override
    public void move() {
        Controller.log("Moving ...");
        model.move();
        Iterator<Pair<Integer, Integer>> it = model.getCoords().iterator();
        this.gameButtons().forEach(b -> b.setCoord(it.next()));
    }

    private List<GameButton> gameButtons() {
        return this.actualGame.getButtons();
    }

    /**
     * 
     */
    @Override
    public boolean isRowOfGame(final GameButton but) {
        return but.getCoord().left == model.getInitialRow();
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
     * @param time
     */
    @Override
    public void setTime(final Time time) {
        ControllerMiniGame.time = time;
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
        return SCORELAB + this.model.getScore();
    }

    /**
     * 
     */
    @Override
    public String toString() {
        return "GameState: " + gameState + ", Time: " + time.getSeconds() + ", Score : " + this.model.getScore();
    }

    private void checkGameState() {
        Controller.log("Game State: " + gameState);
    }

}
