package javagotchi.model.needs;
/**
 * Class that defines the hunger need
 * @author elisabetz
 *
 */
public class Hunger extends AbstractNeed {
    
    final private static int INC = 20;
    final private static int DEC = 10;
    final private static int INIT = 70;
    
    /**
     * Constructor; it sets the initial value of the level
     */
    public Hunger() {
        this.setLevel(INIT);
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
