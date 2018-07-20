package javagotchi.model.needs;
/**
 * Class that defines the hunger need.
 * @author elisabetz
 *
 */
public class Hunger extends AbstractNeed {
    private static final int INC = 20;
    private static final int DEC = 5;
    private static final int INIT = 70;

    /**
     * Constructor; it sets the initial value of the level.
     */
    public Hunger() {
        this.setLevel(INIT);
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
