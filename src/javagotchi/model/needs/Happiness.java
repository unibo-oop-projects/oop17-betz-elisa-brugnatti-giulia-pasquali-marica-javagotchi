package javagotchi.model.needs;
/**
 * Class that defines the happiness of the animal
 * 
 * @author elisabetz
 */
public class Happiness extends AbstractNeed {
    
    final private static int INC = 20;
    final private static int DEC = 15;
    final private static int INIT = 80;
    
    /**
     * Constructor; it sets the initial value of the level
     */
    public Happiness() {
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
