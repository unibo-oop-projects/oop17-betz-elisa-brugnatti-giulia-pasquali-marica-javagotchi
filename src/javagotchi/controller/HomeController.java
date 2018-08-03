package javagotchi.controller;

import java.awt.event.ActionListener;
import javax.swing.Timer;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;

public class HomeController {
	
	private static final int DROP_CLEANLINESS_DELAY = 15000; // milliseconds
	private static final int DROP_ENERGY_DELAY = 20000; // milliseconds
	private static final int DROP_HUNGER_DELAY = 10000; // milliseconds
	private static final int UPDATE_AGE_DELAY = 200000; // milliseconds
	
	private Javagotchi javagotchi;
	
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
	private ProgressBar cleanliness;
	@FXML
	private ProgressBar hunger;
	@FXML
	private ProgressBar happiness;
	@FXML
	private ProgressBar energy;
	@FXML
	private ProgressBar health;
	@FXML
	private ProgressBar discipline;
	
	@FXML
	private final EventHandler<ActionEvent> evhPlay = e -> this.javagotchi.play();
	@FXML
	private final EventHandler<ActionEvent> evhCure = e -> this.javagotchi.cure();
	@FXML
	private final EventHandler<ActionEvent> evhClean = e -> this.javagotchi.clean();
	@FXML
	private final EventHandler<ActionEvent> evhSleep = e -> this.javagotchi.sleep();
	@FXML
	private final EventHandler<ActionEvent> evhFeed = e -> this.javagotchi.feed();
	@FXML
	private final EventHandler<ActionEvent> evhScold = e -> this.javagotchi.scold();

	private ActionListener dropCleanliness;
	private ActionListener dropEnergy;
	private ActionListener dropHunger;
	
	private Timer dropCleanlinessTimer;
	private Timer dropEnergyTimer;
	private Timer dropHungerTimer;
	
	/**
	 * Home controller constructor. It sets the progress bars initial values, 
	 * the avatar image, the buttons event handlers and the timers.
	 * 
	 * @param javagotchi
	 *            the javagotchi chosen to play
	 */
	public HomeController(final Javagotchi javagotchi) {
		this.javagotchi = javagotchi;
		this.setBarsInitialValues();
		this.setAvatarImage();
		this.setEventHandlers();
		this.setTimers();
	}
	
	private void setBarsInitialValues() {
		this.cleanliness.setProgress(this.javagotchi.getCleanliness().getLevel());
		this.discipline.setProgress(this.javagotchi.getDiscipline().getLevel());
		this.energy.setProgress(this.javagotchi.getEnergy().getLevel());
		this.happiness.setProgress(this.javagotchi.getHappiness().getLevel());
		this.health.setProgress(this.javagotchi.getHealth().getLevel());
		this.hunger.setProgress(this.javagotchi.getHunger().getLevel());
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
	
	private void setEventHandlers() {
		this.play.setOnAction(evhPlay);
		this.cure.setOnAction(evhCure);
		this.clean.setOnAction(evhClean);
		this.sleep.setOnAction(evhSleep);
		this.feed.setOnAction(evhFeed);
		this.scold.setOnAction(evhScold);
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
}
