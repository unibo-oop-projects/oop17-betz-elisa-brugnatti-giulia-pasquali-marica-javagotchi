package javagotchi.model.needs;

import java.io.Serializable;

public class NeedsImpl implements Needs,Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1097864417714871360L;
	private final Cleanliness cleanliness;
	private final Discipline discipline;
	private final Energy energy;
	private final Happiness happiness;
	private final Health health;
	private final Hunger hunger;
	
	public NeedsImpl() {
		cleanliness = new Cleanliness();
		discipline = new Discipline();
		energy = new Energy();
		happiness = new Happiness();
		health = new Health();
		hunger = new Hunger();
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

	public final boolean somethingHasReachedTheDeathLevel() {
		return (this.cleanliness.hasReachedTheDeathLevel() 
			|| this.discipline.hasReachedTheDeathLevel()
			|| this.energy.hasReachedTheDeathLevel()
			|| this.happiness.hasReachedTheDeathLevel()
			|| this.health.hasReachedTheDeathLevel()
			|| this.hunger.hasReachedTheDeathLevel());
	}
}
