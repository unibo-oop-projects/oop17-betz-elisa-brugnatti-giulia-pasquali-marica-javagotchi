package javagotchi.controller;

import java.io.File;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.view.home.HomeView;

public class HomeController {

	private HomeView hv;
	private Javagotchi javagotchi;
	
	/**
	 * Home controller constructor.
	 * 
	 * @param hv; the home view (DECIDERE COME GESTIRE LA COSA...PROBABILEMTE NON COSI..)
	 * @param javagotchi; the javagotchi chosen to play
	 */
	public HomeController(HomeView hv, Javagotchi javagotchi) {
		this.hv = hv;
		this.javagotchi = javagotchi; 
	}
	
	public void setInitLevels() {
		hv.getCleanliness().setProgress(this.javagotchi.getCleanliness().getLevel());
		hv.getDiscipline().setProgress(this.javagotchi.getDiscipline().getLevel());
		hv.getEnergy().setProgress(this.javagotchi.getEnergy().getLevel());
		hv.getHappiness().setProgress(this.javagotchi.getHappiness().getLevel());
		hv.getHealth().setProgress(this.javagotchi.getHealth().getLevel());
		hv.getHunger().setProgress(this.javagotchi.getHunger().getLevel());
	}	

	public void setAvatarImage() {
		String imgpath = "";
		if (this.javagotchi.getInformation().getAvatar() == Avatar.CAT) {
			imgpath = "cat.gif";
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.PANDA) {
			imgpath = "panda.gif";
		} else if (this.javagotchi.getInformation().getAvatar() == Avatar.FOX) {
			imgpath = "fox.gif";
		}
		 File file = new File(HomeView.class.getClassLoader().getResource(imgpath).toExternalForm());
		 Image image = new Image(file.toURI().toString());
	     hv.getAvatar().setImage(image);
	}
	
	/**
	 * Method to feed the javagotchi. 
	 * It increases the Hunger and the Happiness but makes the Cleanliness drop.
	 */
	public final void feed() {
		this.javagotchi.getHunger().incLevel();
		this.javagotchi.getHappiness().incLevel();
		this.javagotchi.getCleanliness().decLevel();
	}

	/**
	 * Method to cure the javagotchi. 
	 * It increases the Health but makes the Happiness drop.
	 */
	public final void cure() {
		this.javagotchi.getHealth().incLevel();
		this.javagotchi.getHappiness().incLevel();	
	}
	
	/**
	 * Method to clean the javagotchi. 
	 * It increases the Cleanliness but makes the Happiness drop.
	 */
	public final void clean() {
		this.javagotchi.getCleanliness().incLevel();
		this.javagotchi.getHappiness().decLevel();
	}
	
	/**
	 * Method to make the javagotchi sleep. 
	 * It increases the Energy but makes the Hunger drop.
	 */
	public final void sleep() {
		this.javagotchi.getEnergy().incLevel();
		this.javagotchi.getHunger().decLevel();
	}
	
	/**
	 * Method to scold the javagotchi. 
	 * It increases the Discipline but makes the Happiness drop.
	 */
	public final void scold() {
		this.javagotchi.getDiscipline().incLevel();
		this.javagotchi.getHappiness().decLevel();
	}
	
	/**
	 * Method to play with the javagotchi. 
	 * It increases the Happiness but makes the Energy, 
	 * the Cleanliness, the Discipline and the Hunger drop.
	 */
	public final void play() {
		//chiama il metodo per giocare e poi torna qua ...
		this.javagotchi.getEnergy().decLevel();
		this.javagotchi.getCleanliness().decLevel();
		this.javagotchi.getDiscipline().decLevel();
		this.javagotchi.getHunger().decLevel();
		this.javagotchi.getHappiness().incLevel();
	}
	

}
