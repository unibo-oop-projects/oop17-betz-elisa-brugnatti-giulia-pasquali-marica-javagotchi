package javagotchi.model.needs;

import java.io.Serializable;

/**
 * This abstract class models a template for the several needs the animal could have. 
 * 
 * @author elisabetz
 *
 */
public abstract class AbstractNeed implements Serializable {
   
    final protected static int MAX_LEVEL = 100;
    final private static int MIN_LEVEL = 40;
    final private static int DEATH_LEVEL = 0;
    
    private int level;

    /**
     * Getter for the level of the need
     * 
     * @return The current level of the need     
     */
    public final int getLevel() {
        return level;
    }
    
    /**
     * Setter for the level of the need 
     */
    public final void setLevel(int value) {
        this.level = value;
    }
    
    /**
     * Method to check if the level of the need reached the Death level 
     * 
     * @return True if the level is fatal; false otherwise
     */
    private final boolean deathLevelReached() {
       return (this.level <= DEATH_LEVEL ); 
    }
    
    /**
     * Method to check if the level of the need reached the Maximum level 
     * 
     * @return True if the level is maximum; false otherwise
     */
    private final boolean maxLevelReached() {
        return (this.level >= MAX_LEVEL); 
     }

    /**
     * Abstract method that indicates how much the level of the need increases
     */
    public abstract void incLevel();
   
    
    /**
     * Abstract method that indicates how much the level of the need decreases
     */
    public abstract void decLevel();
    
    
    /**
     * Method to raise the need
     * (this is a Template Method)
     */
    public final void raise() {
        if(!maxLevelReached()) {
            incLevel();   
        }
    }
    
    /**
     * Method to drop the need
     * (this is a Template Method)
     */
    public final void reduction() {
        if(!deathLevelReached()) {
            decLevel();
        }
    }
    
    
}
