package javagotchi.model.needs;

/**
 * Class that defines the hunger need.
 * 
 * @author elisabetz
 *
 */
public class Hunger extends AbstractNeed {
    /**
     * 
     */
    private static final long serialVersionUID = -6456092539009377451L;
    private static final double INC = 0.25;
    private static final double DEC = 0.1;
    private static final double INIT = 0.7;

    /**
     * Constructor; it sets the initial value of the level.
     */
    public Hunger() {
        super();
        this.setLevel(INIT);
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
