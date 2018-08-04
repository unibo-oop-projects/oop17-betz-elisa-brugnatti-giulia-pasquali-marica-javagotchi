package javagotchi.model.needs;

import java.io.Serializable;

/**
 * This abstract class models a template for the several 
 * needs the animal has.
 * 
 * @author elisabetz
 *
 */
public abstract class AbstractNeed implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -7667249865943462372L;
	
	public static final double MAX_LEVEL = 1.0;
	public static final double MIN_LEVEL = 0.5;
	public static final double DEATH_LEVEL = 0;
	
	private double level;

	/**
	 * Getter for the level of the need.
	 * 
	 * @return The current level of the need.
	 */
	public final double getLevel() {
		return level;
	}

	/**
	 * Setter for the level of the need.
	 * 
	 * @param value
	 */
	public final void setLevel(final double value) {
		this.level = value;
	}

	/**
	 * Method to check if the level of the need reached the Death level.
	 * 
	 * @return True if the level is fatal; false otherwise
	 */
	public boolean hasReachedTheDeathLevel() {
		return (this.level <= DEATH_LEVEL);
	}

	/**
	 * Method to check if the level of the need reached the Maximum level.
	 * 
	 * @return True if the level is maximum; false otherwise
	 */
	private boolean hasReachedTheMaximumLevel() {
		return (this.level >= MAX_LEVEL);
	}

	/**
	 * Abstract method that indicates how much the level of the need increases.
	 */
	public abstract void incLevel();

	/**
	 * Abstract method that indicates how much the level of the need decreases.
	 */
	public abstract void decLevel();

	/**
	 * Method to raise the need (this is a Template Method).
	 */
	public final void raise() {
		incLevel();
		if (this.hasReachedTheMaximumLevel()) {
			setLevel(MAX_LEVEL);
		} 
	}

	/**
	 * Method to drop the need (this is a Template Method).
	 */
	public final void reduce() {
		decLevel();
		if (this.hasReachedTheDeathLevel()) {
			setLevel(DEATH_LEVEL);
		}
	}

}
