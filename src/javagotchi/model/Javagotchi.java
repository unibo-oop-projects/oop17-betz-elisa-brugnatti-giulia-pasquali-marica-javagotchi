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

}
