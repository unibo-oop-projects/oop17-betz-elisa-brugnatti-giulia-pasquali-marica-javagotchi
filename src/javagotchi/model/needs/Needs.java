package javagotchi.model.needs;

public interface Needs {

	Cleanliness getCleanliness();

	Discipline getDiscipline();

	Energy getEnergy();

	Happiness getHappiness();

	Health getHealth();

	Hunger getHunger();
	
	boolean somethingHasReachedTheDeathLevel();

}
