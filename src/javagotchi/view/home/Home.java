package javagotchi.view.home;

import javafx.fxml.FXMLLoader;
import javagotchi.controller.home.HomeController;

/**
 * Class that implements the home view.
 * @author elisa
 *
 */
public class Home implements MyView {

    private final HomeController homecontroller;

    /** 
     * Home view constructor.
     * @param homecontroller the home controller
     */
    public Home(final HomeController homecontroller) {
        super();
        this.homecontroller = homecontroller;
    }

    /**
     * Method to show the home view.
     * 
     */
    public final void show() {
        //loading the fxml file
        this.homecontroller.setFXMLLoader(new FXMLLoader());

        //starting the GUI
        this.homecontroller.init();
        this.homecontroller.getStage().show();
    }
}

