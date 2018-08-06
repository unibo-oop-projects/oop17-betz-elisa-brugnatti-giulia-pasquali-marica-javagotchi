package javagotchi.controller.home;

import java.io.IOException;
import java.util.Optional;
import javax.swing.Timer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.JVApplication;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.needs.AbstractNeed;
import javagotchi.view.menu.SavedAvatarMenu;

public class HomeControllerImpl implements HomeController {

	private static final int DROP_CLEANLINESS_DELAY = 9000; // milliseconds
	private static final int DROP_ENERGY_DELAY = 10000; // milliseconds
	private static final int DROP_HUNGER_DELAY = 7000; // milliseconds
	private static final int UPDATE_AGE_DELAY = 100000; // milliseconds
	
	private final Javagotchi javagotchi;
	@FXML
	private Pane root;
	@FXML
	private ImageView gender;
	@FXML
	private ImageView avatar;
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
	private Label name;
	@FXML
	private Label age;
	
	private final Stage stage; 
	private final SavedAvatarMenu<?> previousPage;
	
	private Timer dropCleanlinessTimer;
	private Timer dropEnergyTimer;
	private Timer dropHungerTimer;
	private Timer updateAgeTimer;

	private String defaultColour;
	private String red = "-fx-accent: #e42929;";
	
	/**
	 * Constructor for the HomeController.
	 * 
	 * @param javagotchi
	 */
	public HomeControllerImpl(final Javagotchi javagotchi, final SavedAvatarMenu<?> previousPage) {
		this.javagotchi = javagotchi;
		this.previousPage = previousPage;
		this.stage = new Stage();
	}
	
	public final Stage getStage() {
		return this.stage;
	}
	
	public final Pane getRoot() {
		return this.root;
	}
	
	public final void setRoot(FXMLLoader loader) {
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
		stopTimers();
		this.previousPage.show();
	}
	
	private void deadJavagotchiAlert() {
		Platform.runLater(() -> {
			final Alert alert = new Alert(AlertType.CONFIRMATION);

			alert.setHeaderText(null);
			alert.setTitle(this.javagotchi.getInformation().getName().toString().toUpperCase() + " IS DEAD!");
			alert.setContentText("\nIt seems you didn't manage to take care of " 
								+ this.javagotchi.getInformation().getName().toString().toUpperCase() 
								+ ".\n\nWhat do you want to do now?\n\n");
			alert.setGraphic(new ImageView(this.getClass().getResource("/rip.png").toString()));

			final ButtonType exit = new ButtonType("Exit");
			final ButtonType menu = new ButtonType("Back to Menu");
			alert.getButtonTypes().setAll(exit, menu);

			final Optional<ButtonType> result = alert.showAndWait();
			if (result.get() == menu) {
				back();
			} else if (result.get() == exit) {
				JVApplication.stop();
			}
		});
	}
	
	private void checkLiveness() {
		if (!this.javagotchi.isAlive()) {
			this.stopTimers();
			deadJavagotchiAlert();
		}
	}
	
	private void updateBar(final ProgressBar bar, final double level) {
		bar.setProgress(level);
		if (level <= AbstractNeed.MIN_LEVEL) {
			bar.setStyle(red);
		} else {
			bar.setStyle(defaultColour);
		}
	}

	private void updateBars() {
		updateBar(cleanlinessBar, this.javagotchi.getNeeds().getCleanliness().getLevel());
		updateBar(disciplineBar, this.javagotchi.getNeeds().getDiscipline().getLevel());
		updateBar(energyBar, this.javagotchi.getNeeds().getEnergy().getLevel());
		updateBar(happinessBar, this.javagotchi.getNeeds().getHappiness().getLevel());
		updateBar(healthBar, this.javagotchi.getNeeds().getHealth().getLevel());
		updateBar(hungerBar, this.javagotchi.getNeeds().getHunger().getLevel());
	}
	
	private void updateAge() {
		age.setText(this.javagotchi.getInformation().getAge().toString());
	}
	
	private void setName() {
		name.setText(this.javagotchi.getInformation().getName().toUpperCase().toString());
	}

	private void setAvatarAppearance() {
		String file = "";
		if (this.javagotchi.getInformation().getAvatar() == Avatar.CAT) {
			file = "/cat.gif";
			defaultColour = "-fx-accent: #d367a4;";
			root.setStyle("-fx-background-color: #fbf2f7;");
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.PANDA) {
			file = "/panda.gif";
			defaultColour = "-fx-accent: #5863b5;";
			root.setStyle("-fx-background-color: #edf2ff;");
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.FOX) {
			file = "/fox.gif";
			defaultColour = "-fx-accent: #eaa83d;";
			root.setStyle("-fx-background-color: #fff8ee;");
		}
		Image avatarImage = new Image(getClass().getResource(file).toExternalForm());
		this.avatar.setImage(avatarImage);
	}
	
	private void setGenderImage() {
		String file = "";
		if (this.javagotchi.getInformation().getGender() == Gender.FEMALE) {
			file = "/female.png";
		} else if (this.javagotchi.getInformation().getGender() == Gender.MALE) {
			file = "/male.png";
		}
		Image genderImage = new Image(getClass().getResource(file).toExternalForm());
		this.gender.setImage(genderImage);
	}
	
	private void setTimers() {
		dropCleanlinessTimer = new Timer(DROP_CLEANLINESS_DELAY, e -> { 
			this.javagotchi.getNeeds().getCleanliness().reduce();
			this.updateBars();
			this.checkLiveness();
		});
		dropEnergyTimer = new Timer(DROP_ENERGY_DELAY, e -> {
			this.javagotchi.getNeeds().getEnergy().reduce();
			this.updateBars();
			this.checkLiveness();
		});
		dropHungerTimer = new Timer(DROP_HUNGER_DELAY, e -> {
			this.javagotchi.getNeeds().getHunger().reduce();
			this.updateBars();
			this.checkLiveness();
		});
		updateAgeTimer = new Timer(UPDATE_AGE_DELAY, e -> updateAge());
	}
	
	public void startTimers() {
		dropCleanlinessTimer.start();
		dropEnergyTimer.start();
		dropHungerTimer.start();
		updateAgeTimer.start();
	}
	
	public void stopTimers() {
		dropCleanlinessTimer.stop();
		dropEnergyTimer.stop();
		dropHungerTimer.stop();
		updateAgeTimer.stop();
	}

	public void init() {
		setName();
		setGenderImage();
		setAvatarAppearance();
		updateBars();
		updateAge();
		setTimers();
		startTimers();
	}

}



