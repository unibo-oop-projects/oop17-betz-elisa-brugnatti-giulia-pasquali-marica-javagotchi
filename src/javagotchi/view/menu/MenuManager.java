package javagotchi.view.menu;

public interface MenuManager {
	/**
	 * this method show the first menu that allows the user choose between start a new game or resume the prevoius one
	 */
	void showStartMenu();
	/**
	 *this method show the information of the Javgotchi saved
	 */
	void showInfoMenu();		//mostra le info riguardo il tamagotchi
	/**
	 * this method show a brief guide for the user in order to understand how to use this game
	 */
	void showGuideMenu();		//mostra una breve guida utente del gioco
	/**
	 * this method show the menu that allows the user initialize the Javagotchi's field
	 */
	void showInitMenu();
	/**
	 * this method show the menu that allows the user if he wants to play with Javagotchi, watch its info or read the guide.
	 */
	void showMainMenu();		//mostra le opzioni iniziali (gioca, info, guida, ...)
	/**
	 * this method show the menu that allows the delete, or create a Javagotchi and to play with it
	 */
	void showSavedAvatarMenu();	//mostra gli slot con gli avatar salvati permette: di eliminarne uno, di crearne uno nuovo, o di giocare
}
