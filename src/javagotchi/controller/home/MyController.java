package javagotchi.controller.home;

import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
/**
 * Controller interface.
 * 
 * @author elisa
 *
 */
public interface MyController {

    /**
     * Getter for the stage.
     * @return the home controller stage.
     */
    Stage getStage();

    /**
     * Method to pass an FXMLLoader to the root.
     * @param loader the FXMLLoader instance
     */
    void setFXMLLoader(FXMLLoader loader);

    /**
     * Method to go back to the previous page. 
     */
    void back();

    /**
     * Method to initialize the view.
     */
    void init();

}
