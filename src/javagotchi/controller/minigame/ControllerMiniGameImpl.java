package javagotchi.controller.minigame;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.Pair;

import javagotchi.controller.home.HomeController;
import javagotchi.controller.minigame.file.SavedData;
import javagotchi.controller.minigame.file.SavedDataImpl;
import javagotchi.controller.minigame.main.MiniGame;
import javagotchi.model.minigame.Model;
import javagotchi.model.minigame.ModelImpl;
import javagotchi.model.minigame.ScoreImpl;
import javagotchi.model.minigame.Time;
import javagotchi.model.minigame.TimeImpl;
import javagotchi.utility.Utility;
import javagotchi.view.minigame.View;
import javagotchi.view.minigame.ViewImpl;
import javagotchi.view.minigame.component.GameButton;

/**
 * 
 * @author marica
 *
 */
public final class ControllerMiniGameImpl implements ControllerMiniGame {

    private final View view = new ViewImpl();
    private final Model model = new ModelImpl();
    private SavedData savedData;
    private HomeController hc;

    private static class LazyController {
        private static final ControllerMiniGame CONTROLLER = new ControllerMiniGameImpl();
    }

    private ControllerMiniGameImpl() {
    }

    /**
     * Gets Controller of MiniGame instance.
     * 
     * @return Controller instance
     */
    public static ControllerMiniGame getInstance() {
        return LazyController.CONTROLLER;
    }

    @Override
    public void newGame() {
        model.initModel();
        view.setViewMiniGame(MiniGame.getFactoryController().getFactoryView().createViewMiniGame());
        view.getViewMiniGame().display();
        this.savedData.deleteGameSaved();
    }

    @Override
    public void startGame() {
        model.setGameState(Model.GameState.START);
        model.getTime().start();
        check();
    }

    @Override
    public void playGame() {
        this.move();
        model.getScore().setCurrentScore();
        view.updateScoreGui(model.getScore().getStringScore());
        view.getViewMiniGame().repaintGameView();
    }

    private void move() {
        final Iterator<Pair<Integer, Integer>> it = model.getGameTable().move().iterator();
        view.getViewMiniGame().getButtons().forEach(b -> b.setCoord(it.next()));
    }

    @Override
    public void pauseGame() {
        view.getViewMiniGame().reActive(false);
        if (model.isGameState(Model.GameState.START)) {
            model.getTime().stopTimer();
        }
        model.setGameState(Model.GameState.PAUSE);
        MiniGame.getFactoryController().getFactoryView().createViewPause().display();
        check();
    }

    @Override
    public void resumeGame() {
        view.getViewMiniGame().reActive(true);
        if (model.getTime().isTimeGame()) {
            model.setTime(model.getTime().restart());
            model.getTime().start();
            model.setGameState(Model.GameState.START);
        } else if (model.getTime().getSeconds() == Time.TIME_START) {
            model.setGameState(Model.GameState.NULL);
        } else {
            MiniGame.getFactoryController().getFactoryView().createDialogGameOver();
            model.setGameState(Model.GameState.OVER);
        }
        check();
    }

    @Override
    public void endGame() {
        model.setGameState(Model.GameState.OVER);
        check();
        model.getTime().stopTimer();
        MiniGame.getFactoryController().getFactoryView().createDialogGameOver();
    }

    @Override
    public void resetGame() {
        view.getViewMiniGame().dispose();
        this.newGame();
    }

    @Override
    public void saveGame() {
        this.savedData.writeGame(model.getScore().getCurrentScore(), view.getViewMiniGame().getButtons(),
                model.getTime().getSeconds());
        view.getViewMiniGame().dispose();
        view.getMainMenu().setEnableContinueGame(true);
        view.getMainMenu().display();
    }

    @Override
    public void continueGame() {
        this.setGame(this.savedData.readGameSaved());
        view.getViewMiniGame().reActive(true);
        view.getViewMiniGame().display();
        model.getTime().start();
        model.setGameState(Model.GameState.START);
        check();
    }

    @SuppressWarnings("unchecked")
    private void setGame(final List<Object> readObject) {
        model.setScore(new ScoreImpl((Integer) readObject.get(0)));
        view.setViewMiniGame(MiniGame.getFactoryController().getFactoryView()
                .createViewMiniGame(((List<GameButton>) readObject.get(1))));
        model.setTime(new TimeImpl((Integer) readObject.get(2)));
        view.getViewMiniGame().setTime(model.getTime().getSeconds());
    }

    @Override
    public void backToMenu() {
        check();
        if (model.isGameState(Model.GameState.OVER)) {
            this.savedData.deleteGameSaved();
            view.getMainMenu().setEnableContinueGame(false);
        }
        view.getViewMiniGame().dispose();
        view.getMainMenu().display();
    }

    @Override
    public void exit() {
        MiniGame.getFactoryController().getMusic().stopAudio();
        this.hc.getTimers().start();
    }

    @Override
    public Model getModel() {
        return model;
    }

    @Override
    public View getView() {
        return view;
    }

    @Override
    public SavedData getSavedData() {
        if (savedData == null) {
            savedData = new SavedDataImpl(model.getGotchi().getInformation().getName());
        }
        return savedData;
    }

    @Override
    public void setHomeController(final HomeController hc) {
        this.hc = hc;
    }

    private void check() {
        Utility.log("Controller: " + model.toString());
    }
}
