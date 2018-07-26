package minigame.main;

/**
 * 
 * @author maric
 *
 */
public final class MainGame {

	private MainGame() {
	}

	/**
	 * 
	 * @param args
	 */
	public static void main(final String[] args) {
		final MiniGame minigame = new MiniGameImpl();
		minigame.startGame();

	}
}
