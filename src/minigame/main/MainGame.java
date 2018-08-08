package minigame.main;

import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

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
		final Javagotchi java = new JavagotchiImpl("Marica", Gender.FEMALE, Avatar.PANDA);
		//java.setInfo("Marica", Gender.FEMALE, Avatar.PANDA);
		final MiniGame minigame = new MiniGameImpl(java);
		final Thread threadMini = new Thread(minigame);
		threadMini.start();
	}
}

