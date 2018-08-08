package javagotchi.controller.home;

import java.io.IOException;
import java.util.Optional;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.JVApplication;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.needs.AbstractNeed;
import javagotchi.view.home.Tutorial;
import javagotchi.view.home.TutorialView;
import javagotchi.view.menu.SavedAvatarMenu;


public class HomeControllerImpl implements HomeController {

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
	 * Constructor for the HomeController.
	 * 
	 * @param javagotchi
	 */
	public HomeControllerImpl(final Javagotchi javagotchi, final SavedAvatarMenu<?> previousPage) {
		this.javagotchi = javagotchi;
		this.previousPage = previousPage;
		this.stage = new Stage();
		this.timers = new TimersImpl(javagotchi, this);
	}
	
	public final Stage getStage() {
		return this.stage;
	}
	
	public final Pane getRoot() {
		return this.root;
	}
	
	public final Timers getTimers() {
		return this.timers;
	}
	
	public final SavedAvatarMenu getPreviousPage() {
		return this.previousPage;
	}
	
	public final void setRoot(final FXMLLoader loader) {
		try {
			this.root = loader.load();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@FXML
	private void play() {
		this.javagotchi.play();
		this.updateBars();
		this.checkLiveness();
	}
	
	@FXML
	private void cure() {
		this.javagotchi.cure();
		this.updateBars();
		this.checkLiveness();
	}
	
	@FXML
	private void clean() {
		this.javagotchi.clean();
		this.updateBars();
		this.checkLiveness();
	}
	
	@FXML
	private void sleep() {
		this.javagotchi.sleep();
		this.updateBars();
		this.checkLiveness();
	}
	
	@FXML
	private void feed() {
		this.javagotchi.feed();
		this.updateBars();
		this.checkLiveness();
	}
	
	@FXML
	private void scold() {
		this.javagotchi.scold();
		this.updateBars();
		this.checkLiveness();
	}
	
	@FXML
	private void back() {
		stage.close();
		timers.stop();
		this.previousPage.getController().writeOnFile();
		this.previousPage.show();
	}
	
	@FXML
	private void showTutorial() {
		Tutorial tutorial = new Tutorial(this.timers);
		tutorial.start();
	}
	
	private void deadJavagotchiAlert() {
		Platform.runLater(() -> {
			final Alert alert = new Alert(AlertType.CONFIRMATION);
			alert.setHeaderText(null);
			alert.setTitle(this.javagotchi.getInformation().getName().toString() + " IS DEAD!");
			alert.setContentText("\nIt seems you didn't manage to take care of " + this.javagotchi.getInformation().getName().toString()
								+ ".\n\nWhat do you want to do now?\n\n");
			alert.setGraphic(new ImageView(this.getClass().getResource("/rip.png").toString()));

			final ButtonType exit = new ButtonType("Exit");
			final ButtonType menu = new ButtonType("Back to Menu");
			alert.getButtonTypes().setAll(exit, menu);

			final Optional<ButtonType> result = alert.showAndWait();
			if (result.get() == menu) {
				back();
			} else if (result.get() == exit) {
				this.previousPage.getController().writeOnFile();
				JVApplication.stop();
			}
		});
	}
	
	public final void checkLiveness() {
		if (!this.javagotchi.isAlive()) {
			timers.stop();
			deadJavagotchiAlert();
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

	public final void updateBars() {
		updateBar(cleanlinessBar, this.javagotchi.getNeeds().getCleanliness().getLevel());
		updateBar(disciplineBar, this.javagotchi.getNeeds().getDiscipline().getLevel());
		updateBar(energyBar, this.javagotchi.getNeeds().getEnergy().getLevel());
		updateBar(happinessBar, this.javagotchi.getNeeds().getHappiness().getLevel());
		updateBar(healthBar, this.javagotchi.getNeeds().getHealth().getLevel());
		updateBar(hungerBar, this.javagotchi.getNeeds().getHunger().getLevel());
	}
	
	public void updateAge() {
		Platform.runLater(new Runnable() {
	        @Override
	        public void run() {
	        	ageLabel.setText(javagotchi.getInformation().getAge().toString());
	        }
	    });
	}
	
	private void setName() {
		nameLabel.setText(this.javagotchi.getInformation().getName().toString().toUpperCase());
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
		final Image avatarImage = new Image(getClass().getResource(file).toExternalForm());
		this.avatarImg.setImage(avatarImage);
	}
	
	private void setGenderImage() {
		String file = "";
		if (this.javagotchi.getInformation().getGender() == Gender.FEMALE) {
			file = "/female.png";
		} else if (this.javagotchi.getInformation().getGender() == Gender.MALE) {
			file = "/male.png";
		}
		final Image genderImage = new Image(getClass().getResource(file).toExternalForm());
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

	public void init() {
		setName();
		setGenderImage();
		setAvatarAppearance();
		setButtonsGraphic();
		updateBars();
		updateAge();
		timers.start();
	}
}
