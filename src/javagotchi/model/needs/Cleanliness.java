package javagotchi.model.needs;

import java.io.Serializable;

/**
 * Class that defines the cleanliness of the animal
 * 
 * @author elisabetz
 */
public class Cleanliness extends AbstractNeed {
 
    final private static int INC = 30;
    final private static int DEC = 5;
    
    /**
     * Constructor; it sets the initial value of the level
     */
    public Cleanliness() {
        this.setLevel(MAX_LEVEL);
    }

    @Override
    public void incLevel() {
        this.setLevel(getLevel()+INC);
    }

    @Override
    public void decLevel() {
       this.setLevel(getLevel()-DEC);     
    }

}
