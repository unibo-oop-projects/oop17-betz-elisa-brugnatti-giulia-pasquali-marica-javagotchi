package javagotchi.model.needs;

import java.io.Serializable;

/**
 * Class that defines the cleanliness of the animal.
 * 
 * @author elisabetz
 */
public class Cleanliness extends AbstractNeed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 444385910981678831L;
	private static final double INC = 0.3;
	private static final double DEC = 0.05;

	/**
	 * Constructor; it sets the initial value of the level.
	 */
	public Cleanliness() {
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
