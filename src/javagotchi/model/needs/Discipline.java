package javagotchi.model.needs;
/**
 * Class that defines the discipline of the animal
 * 
 * @author elisabetz
 */
public class Discipline extends AbstractNeed {
    
    final private static int INC = 20;
    final private static int DEC = 7;
    final private static int INIT = 60;
    
    /**
     * Constructor; it sets the initial value of the level
     */
    public Discipline() {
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
