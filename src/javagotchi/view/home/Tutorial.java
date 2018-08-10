package javagotchi.view.home;

import javafx.fxml.FXMLLoader;
import javagotchi.controller.home.TutorialController;

/**
 * Class that implements the tutorial view.
 * @author elisa
 *
 */
public class Tutorial implements MyView {

    private final TutorialController tutorialcontroller;

    /**
     * Tutorial constructor.
     * @param tutorialcontroller the tutorial controller
     */
    public Tutorial(final TutorialController tutorialcontroller) {
        super();
        this.tutorialcontroller = tutorialcontroller;
    }

    /**
     * Method to show the tutorial view.
     */
    public final void show() {
        //loading fxml file
        this.tutorialcontroller.setFXMLLoader(new FXMLLoader());

        //setting and showing the tutorial
        this.tutorialcontroller.init();
        this.tutorialcontroller.getStage().show();
    }
}
