package javagotchi.model.needs;

/**
 * This abstract class models a template for the several needs the animal could have. 
 * 
 * @author elisabetz
 *
 */
public abstract class AbstractNeed {
   
    final private static int MAX_LEVEL = 10;
    final private static int MIN_LEVEL = 4;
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
     * Method to increase the level of the need
     */
    protected final void incLevel() {
        this.level++;
    }
    
    /**
     * Method to decrease the level of the need
     */
    protected final void decLevel() {
        this.level--;
    }
    
    /**
     * Method to check if the level value of the need is included between the death level and the maximum value 
     * 
     * @return True if the level is ok; false otherwise
     */
    protected final boolean checklevel() {
       return (this.level > DEATH_LEVEL ) && (this.level < MAX_LEVEL); 
    }
    
    /**
     * Abstract method that indicates how the need rises
     */
    public abstract void Raise(); 
    
    /**
     * Abstract method that indicates how the need drops
     */
    public abstract void Reduction();
    
    
}
