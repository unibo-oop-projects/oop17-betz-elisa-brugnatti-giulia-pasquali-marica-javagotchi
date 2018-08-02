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
    private static final double DEC = 0.8;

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
