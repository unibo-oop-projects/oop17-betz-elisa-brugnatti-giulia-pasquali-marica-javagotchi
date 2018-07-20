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

}
