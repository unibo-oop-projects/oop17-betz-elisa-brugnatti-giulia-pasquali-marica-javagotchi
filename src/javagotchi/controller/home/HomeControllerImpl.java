package javagotchi.controller.home;

import javax.swing.SwingUtilities;

import javafx.application.Platform;
import javafx.stage.Stage;
import javagotchi.controller.minigame.main.MiniGame;
import javagotchi.controller.minigame.main.MiniGameImpl;
import javagotchi.model.Javagotchi;
import javagotchi.view.home.GameArea;
import javagotchi.view.home.Home;
import javagotchi.view.home.Tutorial;
import javagotchi.view.menu.SavedAvatarMenu;

/**
 * Class that implements the controller to manage the home view.
 * @author elisa
 *
 */
public class HomeControllerImpl implements HomeController {

    private final Javagotchi javagotchi;
    private final SavedAvatarMenu<?> previousPage;
    private Timers timers;

    /**
     * Constructor for the Home Controller.
     * 
     * @param javagotchi the javagotchi chosen to play
     * @param previousPage the previous menu page
     */
    public HomeControllerImpl(final Javagotchi javagotchi, final SavedAvatarMenu<?> previousPage) {
        this.javagotchi = javagotchi;
        this.previousPage = previousPage;
    }

    /**
     * Getter for the javagotchi.
     * @return the home controller javagotchi.
     */
    public final Javagotchi getJavagotchi() {
        return this.javagotchi;
    }

    /**
     * Getter for the previous page.
     * @return the previous page.
     */
    public final SavedAvatarMenu<?> getPreviousPage() {
        return this.previousPage;
    }

    /**
     * Getter for the timers.
     * @return the home controller timers.
     */
    public final Timers getTimers() {
        return this.timers;
    }

    /**
     * Method to initialize and start timers.
     * @param homeview the home view that timers will update in the time
     */
    public final void startTimers(final Home homeview) {
        this.timers = new TimersImpl(this, homeview);
        this.timers.start();
    }


    /**
     * Method to call when the action "play" is performed on the home view.
     */
    public void playHandler() {
        this.javagotchi.play();
        this.timers.stop();
        final MiniGame mg = new MiniGameImpl(this);
        SwingUtilities.invokeLater(() -> new Thread(mg).start());
    }


    /**
     * Method to call when the action "go back" is performed on the home view.
     * It takes the Stage as an argument to close it.
     * @param stage  the stage to be closed
     */
    public void backHandler(final Stage stage) {
        stage.close();
        this.timers.stop();
        this.previousPage.getController().writeOnFile();
        this.previousPage.show();
    }


    /**
     * Method to call when the action "show tutorial" is performed on the home view.
     */
    public void tutorialHandler() {
        final GameArea gameArea = new GameArea(new Tutorial(this.timers));
        Platform.runLater(() -> gameArea.showArea());
    }


    /**
     * Method to check if the javagotchi is alive. 
     * @throws DeathException if the javagotchi is dead.
     */
    public void checkLiveness() throws DeathException {
        if (!this.javagotchi.isAlive()) {
            this.timers.stop();
            throw new DeathException(this);
        }
    }

}
