package javagotchi.model.needs;

/**
 * Class that defines the discipline of the animal.
 * 
 * @author elisabetz
 */
public class Discipline extends AbstractNeed {
	/**
	 * 
	 */
	private static final long serialVersionUID = 8908416313745849999L;
	private static final double INC = 0.2;
	private static final double DEC = 0.3;
	private static final double INIT = 0.6;

	/**
	 * Constructor; it sets the initial value of the level.
	 */
	public Discipline() {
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
