package javagotchi.model.needs;
/**
 * Class that defines the energy of the animal
 * 
 * @author elisabetz
 */
public class Energy extends AbstractNeed {

    final private static int INC = 30;
    final private static int DEC = 20;
    
    /**
     * Constructor; it sets the initial value of the level
     */
    public Energy() {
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
