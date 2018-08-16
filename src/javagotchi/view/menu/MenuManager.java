package javagotchi.view.menu;

public interface MenuManager {
	/**
	 * this method show the first menu that allows the user choose between start a new game or resume the prevoius one
	 */
	void showStartMenu();
	
	/**
	 *this method show the information of the Javgotchi saved
	 */
	void showInfoMenu();		

	/**
	 * this method show the menu that allows the user initialize the Javagotchi's field
	 */
	void showInitMenu();
	
	/**
	 * this method show the menu that allows the user if he wants to play with Javagotchi, watch its info or read the guide.
	 */
	void showMainMenu();
	
	/**
	 * this method show the menu that allows the delete, or create a Javagotchi and to play with it
	 */
	void showSavedAvatarMenu();	
}
