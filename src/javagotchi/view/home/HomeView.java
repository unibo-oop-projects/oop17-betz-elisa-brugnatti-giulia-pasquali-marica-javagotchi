package javagotchi.view.home;

import java.io.IOException;
import javax.swing.Timer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.needs.AbstractNeed;

public class HomeView extends Application{

	private static final int DROP_CLEANLINESS_DELAY = 10000; // milliseconds
	private static final int DROP_ENERGY_DELAY = 20000; // milliseconds
	private static final int DROP_HUNGER_DELAY = 15000; // milliseconds
	private static final int UPDATE_AGE_DELAY = 200000; // milliseconds
	
	private Javagotchi javagotchi;
	@FXML
	private Pane root;
	@FXML
	private ImageView gender;
	@FXML
	private ImageView avatar;
	@FXML
	private Button play;
	@FXML
	private Button cure;
	@FXML
	private Button clean;
	@FXML
	private Button sleep;
	@FXML
	private Button feed;
	@FXML
	private Button scold;
	@FXML
	private Button back;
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

	private Timer dropCleanlinessTimer;
	private Timer dropEnergyTimer;
	private Timer dropHungerTimer;
	private Timer updateAgeTimer;

	private String defaultColour;
	private String red = "-fx-accent: #e42929;";
	
	
	/**
	 * Constructor for the HomeView.
	 * 
	 * @param javagotchi
	 */
	public HomeView(final Javagotchi javagotchi) {
		this.javagotchi = javagotchi;
	}
	
	@FXML
	public final void play() {
		this.javagotchi.play();
		this.updateBarsValuesAndColours();
	}
	@FXML
	public final void cure() {
		this.javagotchi.cure();
		this.updateBarsValuesAndColours();
	}
	@FXML
	public final void clean() {
		this.javagotchi.clean();
		this.updateBarsValuesAndColours();
	}
	@FXML
	public final void sleep() {
		this.javagotchi.sleep();
		this.updateBarsValuesAndColours();
	}
	@FXML
	public final void feed() {
		this.javagotchi.feed();
		this.updateBarsValuesAndColours();
	}
	@FXML
	public final void scold() {
		this.javagotchi.scold();
		this.updateBarsValuesAndColours();
	}
	
	private void updateBar(final ProgressBar bar, final double level) {
		bar.setProgress(level);
		if (level <= AbstractNeed.MIN_LEVEL) {
			bar.setStyle(red);
		} else {
			bar.setStyle(defaultColour);
		}
	}

	private void updateBarsValuesAndColours() {
		updateBar(cleanlinessBar, this.javagotchi.getCleanliness().getLevel());
		updateBar(disciplineBar, this.javagotchi.getDiscipline().getLevel());
		updateBar(energyBar, this.javagotchi.getEnergy().getLevel());
		updateBar(happinessBar, this.javagotchi.getHappiness().getLevel());
		updateBar(healthBar, this.javagotchi.getHealth().getLevel());
		updateBar(hungerBar, this.javagotchi.getHunger().getLevel());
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
			file = "cat.gif";
			defaultColour = "-fx-accent: #d367a4;";
			root.setStyle("-fx-background-color: #fbf2f7;");
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.PANDA) {
			file = "panda.gif";
			defaultColour = "-fx-accent: #5863b5;";
			root.setStyle("-fx-background-color: #edf2ff;");
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.FOX) {
			file = "fox.gif";
			defaultColour = "-fx-accent: #eaa83d;";
			root.setStyle("-fx-background-color: #fff8ee;");
		}
		Image avatarImage = new Image(getClass().getResource(file).toExternalForm());
		this.avatar.setImage(avatarImage);
	}
	
	private void setGenderImage() {
		String file = "";
		if (this.javagotchi.getInformation().getGender() == Gender.FEMALE) {
			file = "female.png";
		} else if (this.javagotchi.getInformation().getGender() == Gender.MALE) {
			file = "male.png";
		}
		Image genderImage = new Image(getClass().getResource(file).toExternalForm());
		this.gender.setImage(genderImage);
	}
	
	private void setTimers() {
		dropCleanlinessTimer = new Timer(DROP_CLEANLINESS_DELAY, e -> { 
			this.javagotchi.getCleanliness().decLevel();
			this.updateBarsValuesAndColours();
		});
		dropEnergyTimer = new Timer(DROP_ENERGY_DELAY, e -> {
			this.javagotchi.getEnergy().decLevel();
			this.updateBarsValuesAndColours();
		});
		dropHungerTimer = new Timer(DROP_HUNGER_DELAY, e -> {
			this.javagotchi.getHunger().decLevel();
			this.updateBarsValuesAndColours();
		});
		updateAgeTimer = new Timer(UPDATE_AGE_DELAY, e -> updateAge());
	}
	
	private void startTimers() {
		dropCleanlinessTimer.start();
		dropEnergyTimer.start();
		dropHungerTimer.start();
		updateAgeTimer.start();
	}
	
	private void stopTimers() {
		dropCleanlinessTimer.stop();
		dropEnergyTimer.stop();
		dropHungerTimer.stop();
		updateAgeTimer.stop();
	}
	
	@Override
	public void init() {
		setName();
		setGenderImage();
		setAvatarAppearance();
		updateBarsValuesAndColours();
		updateAge();
		setTimers();
	}
	
	public final void start(Stage stage) {
		//setting default close operations
		EventHandler<WindowEvent> close = e -> {
		this.stopTimers();
			try {
				this.stop();
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		};
		stage.setOnCloseRequest(close);

		//loading the fxml file
		FXMLLoader loader = new FXMLLoader();
		loader.setLocation(getClass().getResource("home.fxml"));
		loader.setController(this);
		try {
			root = (Pane) loader.load();
		} catch (IOException e1) {
			e1.printStackTrace();
		}

		//starting the GUI
		Scene scene = new Scene(root);
		stage.setScene(scene);
		this.init();
		this.startTimers();
		stage.show();
	}

	public static final void showHomeView(final Javagotchi javagotchi) {
			HomeView homeview = new HomeView(javagotchi);
			Stage stage = new Stage();
			homeview.start(stage);
	}
	
	
}
