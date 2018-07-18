package javagotchi.model.needs;

import java.io.Serializable;

/**
 * Class that defines the cleanliness of the animal.
 * 
 * @author elisabetz
 */
public class Cleanliness extends AbstractNeed {
 
    private static final int INC = 30;
    private static final int DEC = 5;

    /**
     * Constructor; it sets the initial value of the level.
     */
    public Cleanliness() {
        this.setLevel(MAX_LEVEL);
    }

    @Override
    public void incLevel() {
        this.setLevel(getLevel() + INC);
    }

    @Override
    public void decLevel() {
       this.setLevel(getLevel() - DEC);
    }

}
