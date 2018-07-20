package javagotchi.model.needs;
/**
 * Class that defines the happiness of the animal.
 * 
 * @author elisabetz
 */
public class Happiness extends AbstractNeed {
    private static final int INC = 20;
    private static final int DEC = 15;
    private static final int INIT = 80;

    /**
     * Constructor; it sets the initial value of the level.
     */
    public Happiness() {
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
