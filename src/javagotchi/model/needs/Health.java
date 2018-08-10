package javagotchi.model.needs;
/**
 * Class that defines the health of the animal.
 * 
 * @author elisabetz
 */
public class Health extends AbstractNeed {
    /**
     * 
     */
    private static final long serialVersionUID = 8407461363824519229L;
    private static final double INC = 0.25;
    private static final double DEC = 0.4;

    /**
     * Constructor; it sets the initial value of the level.
     */
    public Health() {
        super();
        this.setLevel(MAX_LEVEL);
    }

    /**
     * Method to increase the level.
     */

    @Override
    public void incLevel() {
        this.setLevel(getLevel() + INC);
    }

    /**
     * Method to decrease the level.
     */
    @Override
    public void decLevel() {
       this.setLevel(getLevel() - DEC);
    }
}
