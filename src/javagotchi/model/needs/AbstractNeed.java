package javagotchi.model.needs;

import java.io.Serializable;

/**
 * This abstract class models a template for the several needs the animal could have. 
 * 
 * @author elisabetz
 *
 */
public abstract class AbstractNeed implements Serializable {
    protected static final int MAX_LEVEL = 100;
    private static final int MIN_LEVEL = 40;
    private static final int DEATH_LEVEL = 0;
    private int level;

    /**
     * Getter for the level of the need.
     * 
     * @return The current level of the need.
     */
    public final int getLevel() {
        return level;
    }

    /**
     * Setter for the level of the need.
     * 
     * @param value 
     */
    public final void setLevel(final int value) {
        this.level = value;
    }
    /**
     * Method to check if the level of the need reached the Death level.
     * 
     * @return True if the level is fatal; false otherwise
     */
    private boolean deathLevelReached() {
       return (this.level <= DEATH_LEVEL); 
    }
    /**
     * Method to check if the level of the need reached the Maximum level.
     * 
     * @return True if the level is maximum; false otherwise
     */
    private boolean maxLevelReached() {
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
     * Method to raise the need
     * (this is a Template Method).
     */
    public final void raise() {
        if (!maxLevelReached()) {
            incLevel();
        }
    }

    /**
     * Method to drop the need
     * (this is a Template Method).
     */
    public final void reduction() {
        if (!deathLevelReached()) {
            decLevel();
        }
    }

}
