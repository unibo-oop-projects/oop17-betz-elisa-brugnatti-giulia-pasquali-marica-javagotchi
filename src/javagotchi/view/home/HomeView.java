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

public class HomeView extends Application{

	private static final int DROP_CLEANLINESS_DELAY = 10000; // milliseconds
	private static final int DROP_ENERGY_DELAY = 20000; // milliseconds
	private static final int DROP_HUNGER_DELAY = 15000; // milliseconds
	
	private Javagotchi javagotchi;
	@FXML
	private Pane root;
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
		disciplineBar.setProgress(this.javagotchi.getDiscipline().getLevel());
		energyBar.setProgress(this.javagotchi.getEnergy().getLevel());
		happinessBar.setProgress(this.javagotchi.getHappiness().getLevel());
		healthBar.setProgress(this.javagotchi.getHealth().getLevel());
		hungerBar.setProgress(this.javagotchi.getHunger().getLevel());
	}

	private void setAvatarImage() {
		String file = "";
		if (this.javagotchi.getInformation().getAvatar() == Avatar.CAT) {
			file = "cat.gif";
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.PANDA) {
			file = "panda.gif";
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.FOX) {
			file = "fox.gif";
		}
		System.out.println(getClass().getResource(file));
		Image avatarImage = new Image(getClass().getResource(file).toExternalForm());
		this.avatar.setImage(avatarImage);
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
	
	public final void startTimers() {
		this.dropCleanlinessTimer.start();
		this.dropEnergyTimer.start();
		this.dropHungerTimer.start();
	}
	
	public final void stopTimers() {
		this.dropCleanlinessTimer.stop();
		this.dropEnergyTimer.stop();
		this.dropHungerTimer.stop();
	}
	
	@Override
	public void init() {
		this.updateBarsValues();
		this.setAvatarImage();
		this.setTimers();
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
			jv.setInfo("panda", Gender.FEMALE, Avatar.FOX);
			HomeView hv = new HomeView(jv);
			Stage stage = new Stage();
			hv.start(stage);
		});
	}
	
	
}
