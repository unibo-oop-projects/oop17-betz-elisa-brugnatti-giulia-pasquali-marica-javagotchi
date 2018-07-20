package javagotchi.model;

import java.io.Serializable;

import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.information.Information;
import javagotchi.model.information.InformationImpl;
import javagotchi.model.needs.*;

/**
 * Class that implements the Javagotchi interface. 
 * It includes and manages information and needs of a pet. 
 *
 */
public class JavagotchiImpl implements Javagotchi, Serializable {

    private final Information information;
    private final Cleanliness cleanliness;
    private final Discipline discipline;
    private final Energy energy;
    private final Happiness happiness;
    private final Health health;
    private final Hunger hunger;


    public Information getInformation() {
        return information;
    }

    public Cleanliness getCleanliness() {
        return cleanliness;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public Energy getEnergy() {
        return energy;
    }

    public Happiness getHappiness() {
        return happiness;
    }

    public Health getHealth() {
        return health;
    }

    public Hunger getHunger() {
        return hunger;
    }

    public JavagotchiImpl() {
        information = new InformationImpl();
        cleanliness = new Cleanliness();
        discipline = new Discipline();
        energy = new Energy();
        happiness = new Happiness();
        health = new Health();
        hunger = new Hunger();
    }

    public void setInfo(String name, Gender gender, Avatar avatar) {
    this.information.setName(name);
    this.information.setGender(gender);
    this.information.setAvatar(avatar);
    System.out.println("JAVAGOTCHIIMPL saved"
                        + "\n\tNAME : " + this.information.getName() 
                        + "\n\tGENDER : " + this.information.getGender() 
                        + "\n\tAVATAR : " + this.information.getAvatar());
    }

    /**
     * Method to feed the javagotchi. 
     * It increases the Hunger and the Happiness but makes the Cleanliness drop.
     */
    public final void feed() {
        this.hunger.incLevel();
        this.happiness.incLevel();
        this.cleanliness.decLevel();
    }

    /**
     * Method to cure the javagotchi. 
     * It increases the Health but makes the Happiness drop.
     */
    public final void cure() {
        this.health.incLevel();
        this.happiness.incLevel();
    }

    /**
     * Method to clean the javagotchi. 
     * It increases the Cleanliness but makes the Happiness drop.
     */
    public final void clean() {
        this.cleanliness.incLevel();
        this.happiness.decLevel();
    }

    /**
     * Method to make the javagotchi sleep. 
     * It increases the Energy but makes the Hunger drop.
     */
    public final void sleep() {
        this.energy.incLevel();
        this.hunger.decLevel();
    }

    /**
     * Method to scold the javagotchi. 
     * It increases the Discipline but makes the Happiness drop.
     */
    public final void scold() {
        this.discipline.incLevel();
        this.happiness.decLevel();
    }

    /**
     * Method to play with the javagotchi. 
     * It increases the Happiness but makes the Energy, 
     * the Cleanliness, the Discipline and the Hunger drop.
     */
    public final void play() {
        this.energy.decLevel();
        this.cleanliness.decLevel();
        this.discipline.decLevel();
        this.hunger.decLevel();
        this.happiness.incLevel();
    }

}
