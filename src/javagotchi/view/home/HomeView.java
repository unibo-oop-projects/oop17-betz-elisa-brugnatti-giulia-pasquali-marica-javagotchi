package javagotchi.view.home;
import javax.swing.Timer;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.controller.HomeController;

//dividere in avatar, button e progress bar ??? DA VALUTARE

public class HomeView extends Application {

        private static final int SCENESIZE = 400;
        private static final int DROP_CLEANLINESS_DELAY = 15000; //milliseconds
        private static final int DROP_ENERGY_DELAY = 20000; //milliseconds
        private static final int DROP_HUNGER_DELAY = 10000; //milliseconds

        private ImageView avatar;
        private Button play;
        private Button cure;
        private Button clean;
        private Button sleep;
        private Button feed;
        private Button scold;
        private ProgressBar cleanliness;
        private ProgressBar hunger;
        private ProgressBar happiness;
        private ProgressBar energy;
        private ProgressBar health;
        private ProgressBar discipline;
        private HomeController hc;

        private final Timer dropCleanlinessTimer = new Timer(DROP_CLEANLINESS_DELAY, hc.getDropCleanliness());
        private final Timer dropEnergyTimer = new Timer(DROP_ENERGY_DELAY, hc.getDropEnergy());
        private final Timer dropHungerTimer = new Timer(DROP_HUNGER_DELAY, hc.getDropHunger());

        /**
         * Constructor for the HomeView.
         * 
         * @param hc
         */
        public HomeView(final HomeController hc) {
            this.hc = hc;
        }

        public final ImageView getAvatar() {
            return avatar;
        }

        public final ProgressBar getCleanliness() {
            return cleanliness;
        }

        public final ProgressBar getHunger() {
            return hunger;
        }

        public final ProgressBar getHappiness() {
            return happiness;
        }

        public final ProgressBar getEnergy() {
            return energy;
        }

        public final ProgressBar getHealth() {
            return health;
        }

        public final ProgressBar getDiscipline() {
            return discipline;
        }


        public final void start(final Stage primaryStage) {
            try {
                Pane root = (Pane) FXMLLoader.load(getClass().getResource("home.fxml"));
                Scene scene = new Scene(root, SCENESIZE, SCENESIZE);
                scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

                this.play.setOnAction(hc.getPlay());
                this.cure.setOnAction(hc.getCure());
                this.clean.setOnAction(hc.getClean());
                this.sleep.setOnAction(hc.getSleep());
                this.feed.setOnAction(hc.getFeed());
                this.scold.setOnAction(hc.getScold());

                hc.setAvatarImage(this);
                hc.setInitLevels(this);

                primaryStage.setScene(scene);
                primaryStage.show();

                this.dropCleanlinessTimer.start();
                this.dropEnergyTimer.start();
                this.dropHungerTimer.start();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

         /**
         * Method to launch the view. (ANDRA' CHIAMATO PER FARLA PARTIRE DOPO IL MENU)
         * 
         */
        public final void homeLaunch() {
            launch();
        }

    }

