package javagotchi.model;

import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.information.Information;
import javagotchi.model.needs.Cleanliness;
import javagotchi.model.needs.Discipline;
import javagotchi.model.needs.Energy;
import javagotchi.model.needs.Happiness;
import javagotchi.model.needs.Health;
import javagotchi.model.needs.Hunger;

/**
 * Javagotchi interface.
 *
 */
public interface Javagotchi {

	void setInfo(String name, Gender gender, Avatar avatar);

	Information getInformation();

	Cleanliness getCleanliness();

	Discipline getDiscipline();

	Energy getEnergy();

	Happiness getHappiness();

	Health getHealth();

	Hunger getHunger();

	/**
	 * Method to play with the javagotchi. It increases the Happiness but makes the
	 * Energy, the Cleanliness, the Discipline and the Hunger drop.
	 */
	void play();

	/**
	 * Method to cure the javagotchi. It increases the Health but makes the
	 * Happiness drop.
	 */
	void cure();

	/**
	 * Method to clean the javagotchi. It increases the Cleanliness but makes the
	 * Happiness drop.
	 */
	void clean();

	/**
	 * Method to make the javagotchi sleep. It increases the Energy but makes the
	 * Hunger drop.
	 */
	void sleep();

	/**
	 * Method to feed the javagotchi. It increases the Hunger and the Happiness but
	 * makes the Cleanliness drop.
	 */
	void feed();

	/**
	 * Method to scold the javagotchi. It increases the Discipline but makes the
	 * Happiness drop.
	 */
	void scold();

	static boolean checkName(String name) {// controlla se il textField del nome del avatar è vuoto o contiene caratteri diversi da lettere
		String firstName = "";
		firstName = name;
		return ((firstName.equals("")  ? false : true) && firstName.chars().allMatch(Character::isLetter));
	}

}
