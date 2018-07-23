package javagotchi.model.needs;
/**
 * Class that defines the health of the animal.
 * 
 * @author elisabetz
 */
public class Health extends AbstractNeed {
    private static final int INC = 25;
    private static final int DEC = 8;

    /**
     * Constructor; it sets the initial value of the level.
     */
    public Health() {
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
