package minigame.view;

import java.util.List;

import minigame.view.component.GameButton;

/**
 * 
 * @author maric
 *
 */
public interface ViewMiniGameInterface {

	/**
	 * 
	 */
	void repaintWorld();

	/**
	 * 
	 * @return list of button
	 */
	List<GameButton> getButtons();

	/**
	 * 
	 * @param sec
	 */
	void setTime(int sec);

	/**
	 * @param score
	 */
	void setScore(String score);

	/**
	 * @param cond
	 */
	void reActive(boolean cond);
}
