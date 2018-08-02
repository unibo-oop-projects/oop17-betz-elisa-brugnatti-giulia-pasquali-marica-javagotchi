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
	private static final double INC = 0.2;
	private static final double DEC = 0.05;
	private static final double INIT = 0.7;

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
