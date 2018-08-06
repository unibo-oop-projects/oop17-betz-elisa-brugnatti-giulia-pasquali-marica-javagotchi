package minigame.model;

/**
 * 
 * @author maric
 *
 */
public class FactoryModelImpl implements FactoryModel {

	/**
	 * 
	 */
	@Override
	public GameTable createGameTable() {
		return new GameTableImpl();
	}

	@Override
	public final Score createScore() {
		return new ScoreImpl();
	}

	@Override
	public final Time createTime(final Integer sec) {
		return new TimeImpl(sec);
	}

}
