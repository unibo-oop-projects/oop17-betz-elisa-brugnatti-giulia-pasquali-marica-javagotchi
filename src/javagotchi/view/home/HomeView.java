package javagotchi.view.home;

import java.awt.event.ActionListener;
import javax.swing.Timer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

public class HomeView extends Application{

	private static final int DROP_CLEANLINESS_DELAY = 1000; // milliseconds
	private static final int DROP_ENERGY_DELAY = 2000; // milliseconds
	private static final int DROP_HUNGER_DELAY = 1000; // milliseconds
	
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
	}
	@FXML
	public final void cure() {
		this.javagotchi.cure();
	}
	@FXML
	public final void clean() {
		this.javagotchi.clean();
	}
	@FXML
	public final void sleep() {
		this.javagotchi.sleep();
	}
	@FXML
	public final void feed() {
		this.javagotchi.feed();
	}
	@FXML
	public final void scold() {
		this.javagotchi.scold();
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

	private void setBarsInitialValues() {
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
		dropCleanliness =  e -> this.javagotchi.getCleanliness().decLevel();
		dropEnergy = e -> this.javagotchi.getEnergy().decLevel();
		dropHunger = e -> this.javagotchi.getHunger().decLevel();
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
		this.setBarsInitialValues();
		this.setAvatarImage();
		this.setTimers();
	}
	
	public final void start(Stage stage) {
		try {
			FXMLLoader loader = new FXMLLoader();
			loader.setLocation(getClass().getResource("home.fxml"));
			loader.setController(this);
			root = (Pane) loader.load();
			Scene scene = new Scene(root);
			stage.setScene(scene);
			this.init();
			this.startTimers();
			stage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(final String[] args) {
		Platform.runLater(() -> {
			Javagotchi jv = new JavagotchiImpl();
			jv.setInfo("ciccio", Gender.FEMALE, Avatar.CAT);
			HomeView hv = new HomeView(jv);
			Stage stage = new Stage();
			hv.start(stage);
		});
	}
	
	
}
