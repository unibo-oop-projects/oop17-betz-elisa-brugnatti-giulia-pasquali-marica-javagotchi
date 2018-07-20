package minigame.controller;

import org.apache.commons.lang3.Pair;

import minigame.model.GameState;
import minigame.model.Model;
import minigame.model.Time;
import minigame.view.ViewGame;
import minigame.view.ViewPause;
import minigame.view.DialogWindows.GameOver;
import minigame.view.DialogWindows.MiniTutorial;
import minigame.view.component.GameButton;

/**
 * @author maric
 *
 */
public interface Controller {

    /**
     * 
     * @return Minitutorial
     */
    MiniTutorial createMiniTutorial();

    /**
     * 
     * @return View Game
     */
    ViewGame createViewGame();

    /**
     * 
     */
    void closeGame();

    /**
     * 
     * @return View GameOver
     */
    GameOver createViewGameOver();

    /**
     * 
     * @return View Pause
     */
    ViewPause createViewPause();

    /**
     * 
     */
    void startGame();

    /**
     * 
     */
    void pauseGame();

    /**
     * 
     */
    void endGame();

    /**
     * 
     */
    void resumeGame();

    /**
     * 
     */
    void reset();

    /**
     * 
     * @return model
     */
    Model getModel();

    /**
     * 
     * @param coord
     *            coord of button
     */
    void add(Pair<Integer, Integer> coord);

    /**
     * 
     */
    void move();

    /**
     * @param but
     *            button
     * @return true if but is in row initial
     */
    boolean isRowOfGame(GameButton but);

    /**
     * 
     * @param time
     *            actual
     */
    void setTime(Time time);

    /**
     * 
     */
    void setTimeLabel();

    /**
     * 
     * @return timelab
     */
    String getTimelab();

    /**
     * 
     * @return scorelab
     */
    String getScorelab();

    /**
     * 
     * Debugging.
     * 
     * @param string
     *            msg
     */
    static void log(final String string) {
        System.out.println(string);
    }

}
