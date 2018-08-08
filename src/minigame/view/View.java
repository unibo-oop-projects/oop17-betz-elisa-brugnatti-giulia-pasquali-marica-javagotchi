package minigame.view;

/**
 * 
 * @author maric
 *
 */
public interface View {

	/**
	 * @return MENU
	 */
	MenuMiniGame getMenu();

	/**
	 * 
	 * @return View Game
	 */
	ViewMiniGame getViewMiniGame();
	
	/**
	 * 
	 * @param viewMiniGame 
	 */
	void setViewMiniGame(ViewMiniGame viewMiniGame);
	
	/**
	 * 
	 * @param sec 
	 */
	void updateTimeGui(int sec);
	
	/**
	 * @param textScore 
	 */
	void updateScoreGui(String textScore);


}
