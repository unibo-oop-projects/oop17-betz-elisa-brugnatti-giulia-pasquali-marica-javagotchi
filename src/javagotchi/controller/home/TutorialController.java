package javagotchi.controller.home;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * Class that implements the controller to manage the tutorial view.
 * @author elisa
 *
 */
public class TutorialController implements MyController {

    private static final int LAST_PAGE = 6;
    private static final int FIRST_PAGE = 1;
    private final Stage stage; 
    private final Timers timers;
    private int currentPage;

     @FXML
     private Pane pane;
     @FXML
     private Button nextBtn;
     @FXML
     private Button backToGameBtn;
     @FXML
     private ImageView tutorialImg;

     /**
      * Tutorial controller constructor.
      * @param timers home controller timers
      */
     public TutorialController(final Timers timers) {
         this.timers = timers;
         this.currentPage = FIRST_PAGE;
         this.stage = new Stage();
         }

     /**
      * Getter for the stage.
      * @return the stage.
      */
     public Stage getStage() {
         return this.stage;
     }

    /**
     * Method to go back to the home.
     */
    @FXML
    public final void back() {
         stage.close();
         timers.start();
         }

    /**
     * Method linked to the nextpage button.
     */
     @FXML
     protected void nextPage() {
         currentPage++;
         if (currentPage < LAST_PAGE) {
             final Image image = new Image(getClass().getResource("/tutorial" + currentPage + ".png").toExternalForm());
             this.tutorialImg.setImage(image);
             } else if (currentPage == LAST_PAGE) {
                 final Image image = new Image(getClass().getResource("/tutorial" + currentPage + ".png").toExternalForm());
                 this.tutorialImg.setImage(image);
                 this.nextBtn.setDisable(true);
                 }
         }

     /** 
      * Method to set the FXML Loader.
      * @param loader the FXML Loader.
      */
     public void setFXMLLoader(final FXMLLoader loader) {
         loader.setLocation(getClass().getResource("/tutorial.fxml"));
         loader.setController(this);
         try {
             this.pane = loader.load();
             } catch (IOException e) {
                 e.printStackTrace();
                 }
    }

    /**
     * Method to initialize the view.
     */
    public void init() {
        this.nextBtn.setGraphic(new ImageView(this.getClass().getResource("/arrow.png").toString()));
        final Scene scene = new Scene(pane);
        this.stage.setScene(scene);
        this.stage.setOnCloseRequest(e -> {
            this.back();
        });
        this.stage.setResizable(false);
        this.timers.stop();
    }
}
