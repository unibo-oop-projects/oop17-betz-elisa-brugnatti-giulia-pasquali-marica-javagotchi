package javagotchi.model;

import java.io.Serializable;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.information.Information;
import javagotchi.model.information.InformationImpl;
import javagotchi.model.needs.Cleanliness;
import javagotchi.model.needs.Discipline;
import javagotchi.model.needs.Energy;
import javagotchi.model.needs.Happiness;
import javagotchi.model.needs.Health;
import javagotchi.model.needs.Hunger;
import javagotchi.model.needs.Needs;
import javagotchi.model.needs.NeedsImpl;

/**
 * Class that implements the Javagotchi interface. It includes and manages
 * information and needs of a pet.
 *
 */
public class JavagotchiImpl implements Javagotchi, Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -3415353151607677561L;
	private final Information information;
	private final Needs needs;
	private boolean alive;
	
	public JavagotchiImpl() {
		information = new InformationImpl();
		needs = new NeedsImpl();
		alive = true;
	}

	public Information getInformation() {
		return information;
	}
	
	public Needs getNeeds() {
		return this.needs;
	}

	public void setInfo(String name, Gender gender, Avatar avatar) {
		this.information.setName(name);
		this.information.setGender(gender);
		this.information.setAvatar(avatar);
		/*System.out.println("JAVAGOTCHIIMPL saved" + "\n\tNAME : " + this.information.getName() + "\n\tGENDER : "
				+ this.information.getGender() + "\n\tAVATAR : " + this.information.getAvatar());*/
	}

	/**
	 * Method to feed the javagotchi. It increases the Hunger and the Happiness but
	 * makes the Cleanliness drop.
	 */
	@Override
	public void feed() {
		needs.getHunger().raise();
		needs.getHappiness().raise();
		needs.getCleanliness().reduce();
	}

	/**
	 * Method to cure the javagotchi. It increases the Health but makes the
	 * Happiness drop.
	 */
	@Override
	public void cure() {
		needs.getHealth().raise();
		needs.getHappiness().raise();
	}

	/**
	 * Method to clean the javagotchi. It increases the Cleanliness but makes the
	 * Happiness drop.
	 */
	@Override
	public void clean() {
		needs.getCleanliness().raise();
		needs.getHunger().reduce();
	}

	/**
	 * Method to make the javagotchi sleep. It increases the Energy but makes the
	 * Hunger drop
	 */
	@Override
	public void sleep() {
		needs.getEnergy().raise();
		needs.getHunger().reduce();
	}

	/**
	 * Method to scold the javagotchi. It increases the Discipline but makes the
	 * Happiness drop.
	 */
	@Override
	public void scold() {
		needs.getDiscipline().raise();
		needs.getHappiness().reduce();
	}

	/**
	 * Method to play with the javagotchi. It increases the Happiness but makes the
	 * Energy, the Cleanliness, the Discipline and the Hunger drop.
	 */
	@Override
	public void play() {
		needs.getEnergy().reduce();
		needs.getCleanliness().reduce();
		needs.getDiscipline().reduce();
		needs.getHunger().reduce();
		needs.getHappiness().raise();
	}

	private void checkLiveness() {
		if (this.needs.somethingHasReachedTheDeathLevel()) {
			this.alive = false;
		} else {
			this.alive = true;
		}
	}
	
	public boolean isAlive() {
		checkLiveness();
		return this.alive;
	}
}

