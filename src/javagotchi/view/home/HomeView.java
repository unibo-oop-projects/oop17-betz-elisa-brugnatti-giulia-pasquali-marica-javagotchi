package javagotchi.view.home;

import java.awt.event.ActionListener;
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
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

public class HomeView extends Application{

	private static final int DROP_CLEANLINESS_DELAY = 10000; // milliseconds
	private static final int DROP_ENERGY_DELAY = 20000; // milliseconds
	private static final int DROP_HUNGER_DELAY = 15000; // milliseconds
	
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
	
	private String barsColour;
	private String barsRed = "-fx-accent: #e42929;";
	
	
	@FXML
	public final void play() {
		this.javagotchi.play();
		this.updateBarsValues();
	}
	@FXML
	public final void cure() {
		this.javagotchi.cure();
		this.updateBarsValues();
	}
	@FXML
	public final void clean() {
		this.javagotchi.clean();
		this.updateBarsValues();
	}
	@FXML
	public final void sleep() {
		this.javagotchi.sleep();
		this.updateBarsValues();
	}
	@FXML
	public final void feed() {
		this.javagotchi.feed();
		this.updateBarsValues();
	}
	@FXML
	public final void scold() {
		this.javagotchi.scold();
		this.updateBarsValues();
	}

	private ActionListener dropCleanliness;
	private ActionListener dropEnergy;
	private ActionListener dropHunger;
	
	private Timer dropCleanlinessTimer;
	private Timer dropEnergyTimer;
	private Timer dropHungerTimer;
	
	/**
	 * Constructor for the HomeView.
	 * 
	 * @param hc
	 */
	public HomeView(final Javagotchi javagotchi) {
		this.javagotchi = javagotchi;
	}

	private void updateBarsValues() {
		cleanlinessBar.setProgress(this.javagotchi.getCleanliness().getLevel());
		if (this.javagotchi.getCleanliness().getLevel()<=this.javagotchi.getCleanliness().MIN_LEVEL) {
			cleanlinessBar.setStyle(barsRed);
		} else {
			cleanlinessBar.setStyle(barsColour);
		}
		disciplineBar.setProgress(this.javagotchi.getDiscipline().getLevel());
		if (this.javagotchi.getDiscipline().getLevel()<=this.javagotchi.getDiscipline().MIN_LEVEL) {
			disciplineBar.setStyle(barsRed);
		} else {
			disciplineBar.setStyle(barsColour);
		}
		energyBar.setProgress(this.javagotchi.getEnergy().getLevel());
		if (this.javagotchi.getEnergy().getLevel()<=this.javagotchi.getEnergy().MIN_LEVEL) {
			energyBar.setStyle(barsRed);
		} else {
			energyBar.setStyle(barsColour);
		}
		happinessBar.setProgress(this.javagotchi.getHappiness().getLevel());
		if (this.javagotchi.getHappiness().getLevel()<=this.javagotchi.getHappiness().MIN_LEVEL) {
			happinessBar.setStyle(barsRed);
		} else {
			happinessBar.setStyle(barsColour);
		}
		healthBar.setProgress(this.javagotchi.getHealth().getLevel());
		if (this.javagotchi.getHealth().getLevel()<=this.javagotchi.getHealth().MIN_LEVEL) {
			healthBar.setStyle(barsRed);
		} else {
			healthBar.setStyle(barsColour);
		}
		hungerBar.setProgress(this.javagotchi.getHunger().getLevel());
		if (this.javagotchi.getHunger().getLevel()<=this.javagotchi.getHunger().MIN_LEVEL) {
			hungerBar.setStyle(barsRed);
		} else {
			hungerBar.setStyle(barsColour);
		}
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
			barsColour = "-fx-accent: #d367a4;";
			root.setStyle("-fx-background-color: #fbf2f7;");
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.PANDA) {
			file = "panda.gif";
			barsColour = "-fx-accent: #5863b5;";
			root.setStyle("-fx-background-color: #edf2ff;");
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.FOX) {
			file = "fox.gif";
			barsColour = "-fx-accent: #eaa83d;";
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
		dropCleanliness =  e -> { 
			this.javagotchi.getCleanliness().decLevel();
			this.updateBarsValues();
		};
		dropEnergy = e -> {
			this.javagotchi.getEnergy().decLevel();
			this.updateBarsValues();
		};
		dropHunger = e -> {
			this.javagotchi.getHunger().decLevel();
			this.updateBarsValues();
		};
		dropCleanlinessTimer = new Timer(DROP_CLEANLINESS_DELAY, dropCleanliness);
		dropEnergyTimer = new Timer(DROP_ENERGY_DELAY, dropEnergy);
		dropHungerTimer = new Timer(DROP_HUNGER_DELAY, dropHunger);
	}
	
	private final void startTimers() {
		this.dropCleanlinessTimer.start();
		this.dropEnergyTimer.start();
		this.dropHungerTimer.start();
	}
	
	private final void stopTimers() {
		this.dropCleanlinessTimer.stop();
		this.dropEnergyTimer.stop();
		this.dropHungerTimer.stop();
	}
	
	@Override
	public void init() {
		setName();
		setGenderImage();
		setAvatarAppearance();
		updateBarsValues();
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

	public static void main(final String[] args) {
		Platform.runLater(() -> {
			Javagotchi jv = new JavagotchiImpl();
			jv.setInfo("giulia", Gender.FEMALE, Avatar.FOX);
			HomeView hv = new HomeView(jv);
			Stage stage = new Stage();
			hv.start(stage);
		});
	}
	
	
}
