package javagotchi.model.needs;
/**
 * Class that defines the energy of the animal.
 * 
 * @author elisabetz
 */
public class Energy extends AbstractNeed {
    private static final int INC = 30;
    private static final int DEC = 20;

    /**
     * Constructor; it sets the initial value of the level.
     */
    public Energy() {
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
