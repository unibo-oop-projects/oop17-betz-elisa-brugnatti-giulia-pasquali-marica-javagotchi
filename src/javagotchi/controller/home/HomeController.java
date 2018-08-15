package javagotchi.controller.home;

import java.io.IOException;
import java.util.Locale;
import javax.swing.SwingUtilities;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.needs.AbstractNeed;
import javagotchi.view.home.Tutorial;
import javagotchi.view.menu.SavedAvatarMenu;
import minigame.main.MainGame;
import minigame.main.MiniGame;

/**
 * Class that implements the controller to manage the home view.
 * @author elisa
 *
 */
public class HomeController implements MyController {

    private static final String RED = "-fx-accent: #e42929;";
    private static final String PINK = "-fx-accent: #d367a4;";
    private static final String BLUE = "-fx-accent: #5863b5;";
    private static final String ORANGE = "-fx-accent: #eaa83d;";
    private static final String PINK_BACKGROUND = "-fx-background-color: #fbf2f7;";
    private static final String BLUE_BACKGROUND = "-fx-background-color: #edf2ff;";
    private static final String ORANGE_BACKGROUND = "-fx-background-color: #fff8ee;";

    private final Javagotchi javagotchi;
    private final Stage stage; 
    private final SavedAvatarMenu<?> previousPage;
    private final Timers timers;
    private String defaultColour;
    @FXML
    private Pane root;
    @FXML
    private ImageView genderImg;
    @FXML
    private ImageView avatarImg;
    @FXML
    private Button playBtn;
    @FXML
    private Button cureBtn;
    @FXML
    private Button cleanBtn;
    @FXML
    private Button sleepBtn;
    @FXML
    private Button feedBtn;
    @FXML
    private Button scoldBtn;
    @FXML
    private Button backBtn;
    @FXML
    private Button tutorialBtn;
    @FXML
    private ProgressBar cleanlinessBar;
    @FXML
    private ProgressBar hungerBar;
    @FXML
    private ProgressBar happinessBar;
    @FXML
    private ProgressBar energyBar;
    @FXML
    private ProgressBar healthBar;
    @FXML
    private ProgressBar disciplineBar;
    @FXML
    private Label nameLabel;
    @FXML
    private Label ageLabel;

    /**
     * Constructor for the Home Controller.
     * 
     * @param javagotchi the javagotchi chosen to play
     * @param previousPage the previous menu page
     */
    public HomeController(final Javagotchi javagotchi, final SavedAvatarMenu<?> previousPage) {
        this.javagotchi = javagotchi;
        this.previousPage = previousPage;
        this.stage = new Stage();
        this.timers = new TimersImpl(this);
    }

    /**
     * Getter for the stage.
     * @return the home controller stage.
     */
    public final Stage getStage() {
        return this.stage;
    }

    /**
     * Getter for the timers.
     * @return the home controller timers.
     */
    public final Timers getTimers() {
        return this.timers;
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
     * Method to pass an FXMLLoader to the root.
     * @param loader the FXMLLoader instance
     */
    public final void setFXMLLoader(final FXMLLoader loader) {
        loader.setLocation(this.getClass().getResource("/home.fxml"));
        loader.setController(this);
        try {
            this.root = loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method linked to the play button.
     */
    @FXML
    protected void play() {
        this.javagotchi.play();
        this.timers.stop();

        //start the minigame
        final MainGame mg = new MainGame(this);
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                mg.start();
            }
        });

        this.updateBars();
        try {
            this.checkLiveness();
        } catch (DeathException deathExc) {
            deathExc.manage();
        }
    }

    /**
     * Method linked to the cure button.
     */
    @FXML
    protected void cure() {
        this.javagotchi.cure();
        this.updateBars();
        try {
            this.checkLiveness();
        } catch (DeathException deathExc) {
            deathExc.manage();
        }
    }

    /**
     * Method linked to the clean button.
     */
    @FXML
    protected void clean() {
        this.javagotchi.clean();
        this.updateBars();
        try {
            this.checkLiveness();
        } catch (DeathException deathExc) {
            deathExc.manage();
        }
    }

    /**
     * Method linked to the sleep button.
     */
    @FXML
    protected void sleep() {
        this.javagotchi.sleep();
        this.updateBars();
        try {
            this.checkLiveness();
        } catch (DeathException deathExc) {
            deathExc.manage();
        }
    }

    /**
     * Method linked to the feed button.
     */
    @FXML
    protected void feed() {
        this.javagotchi.feed();
        this.updateBars();
        try {
            this.checkLiveness();
        } catch (DeathException deathExc) {
            deathExc.manage();
        }
    }

    /**
     * Method linked to the scold button.
     */
    @FXML
    protected void scold() {
        this.javagotchi.scold();
        this.updateBars();
        try {
            this.checkLiveness();
        } catch (DeathException deathExc) {
            deathExc.manage();
        }
    }

    /**
     * Method to go back to the previous menu. 
     */
    @FXML
    public void back() {
        this.stage.close();
        this.timers.stop();
        this.previousPage.getController().writeOnFile();
        this.previousPage.show();
    }

    /**
     * Method linked to the tutorial button.
     */
    @FXML
    protected void showTutorial() {
        final Tutorial tutorial = new Tutorial(new TutorialController(this.timers));
        tutorial.show();
    }

    /**
     * Method to check if the javagotchi is alive. 
     * @throws DeathException if the javagotchi is dead.
     */
    protected final void checkLiveness() throws DeathException {
        if (!this.javagotchi.isAlive()) {
            this.timers.stop();
            MiniGame.getFactoryController().getControllerMiniGame().getSavedData().deleteGameSaved();
            throw new DeathException(this);
        }
    }

    private void updateBar(final ProgressBar bar, final double level) {
        bar.setProgress(level);
        if (level <= AbstractNeed.MIN_LEVEL) {
            bar.setStyle(RED);
        } else {
            bar.setStyle(defaultColour);
        }
    }

    /**
     * Method to update the needs progress bars. 
     */
    protected final void updateBars() {
        this.updateBar(this.cleanlinessBar, this.javagotchi.getNeeds().getCleanliness().getLevel());
        this.updateBar(this.disciplineBar, this.javagotchi.getNeeds().getDiscipline().getLevel());
        this.updateBar(this.energyBar, this.javagotchi.getNeeds().getEnergy().getLevel());
        this.updateBar(this.happinessBar, this.javagotchi.getNeeds().getHappiness().getLevel());
        this.updateBar(this.healthBar, this.javagotchi.getNeeds().getHealth().getLevel());
        this.updateBar(this.hungerBar, this.javagotchi.getNeeds().getHunger().getLevel());
    }

    /**
     * Method to update the javagotchi's age.
     */
    protected void updateAge() {
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                ageLabel.setText(javagotchi.getInformation().getAge().toString());
            }
        });
    }

    /**
     * Method to set the javagotchi's name on the view.
     */
    protected final void setName() {
        this.nameLabel.setText(this.javagotchi.getInformation().getName().toString().toUpperCase(Locale.ROOT));
    }

    private void setAvatarAppearance() {
        String file = "";
        if (this.javagotchi.getInformation().getAvatar() == Avatar.CAT) {
            file = "/cat.gif";
            defaultColour = PINK;
            root.setStyle(PINK_BACKGROUND);
        } else if (this.javagotchi.getInformation().getAvatar() == Avatar.PANDA) {
            file = "/panda.gif";
            defaultColour = BLUE;
            root.setStyle(BLUE_BACKGROUND);
        } else if (this.javagotchi.getInformation().getAvatar() == Avatar.FOX) {
            file = "/fox.gif";
            defaultColour = ORANGE;
            root.setStyle(ORANGE_BACKGROUND);
        }
        final Image avatarImage = new Image(this.getClass().getResource(file).toExternalForm());
        this.avatarImg.setImage(avatarImage);
    }

    private void setGenderImage() {
        String file = "";
        if (this.javagotchi.getInformation().getGender() == Gender.FEMALE) {
            file = "/female.png";
        } else if (this.javagotchi.getInformation().getGender() == Gender.MALE) {
            file = "/male.png";
        }
        final Image genderImage = new Image(this.getClass().getResource(file).toExternalForm());
        this.genderImg.setImage(genderImage);
    }

    private void setButtonsGraphic() {
        this.feedBtn.setGraphic(new ImageView(this.getClass().getResource("/feed.png").toString()));
        this.feedBtn.setTooltip(new Tooltip("Feed"));
        this.scoldBtn.setGraphic(new ImageView(this.getClass().getResource("/scold.png").toString()));
        this.scoldBtn.setTooltip(new Tooltip("Scold"));
        this.playBtn.setGraphic(new ImageView(this.getClass().getResource("/play.png").toString()));
        this.playBtn.setTooltip(new Tooltip("Play"));
        this.cleanBtn.setGraphic(new ImageView(this.getClass().getResource("/clean.png").toString()));
        this.cleanBtn.setTooltip(new Tooltip("Clean"));
        this.cureBtn.setGraphic(new ImageView(this.getClass().getResource("/cure.png").toString()));
        this.cureBtn.setTooltip(new Tooltip("Cure"));
        this.sleepBtn.setGraphic(new ImageView(this.getClass().getResource("/sleep.png").toString()));
        this.sleepBtn.setTooltip(new Tooltip("Sleep"));
        this.tutorialBtn.setGraphic(new ImageView(this.getClass().getResource("/tutorial.gif").toString()));
        this.tutorialBtn.setTooltip(new Tooltip("Tutorial"));
    }

    /**
     * Method to initialize the home view.
     */
    public void init() {
        final Scene scene = new Scene(root);
        stage.setScene(scene);
        this.stage.setOnCloseRequest(e -> {
            this.timers.stop();
            this.previousPage.getController().writeOnFile();
            System.exit(0);
        });
        this.stage.setResizable(false);
        this.setName();
        this.setGenderImage();
        this.setAvatarAppearance();
        this.setButtonsGraphic();
        this.updateBars();
        this.updateAge();
        this.timers.start();
    }
}
