package javagotchi.view.menu;

import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import javagotchi.model.information.Avatar;

public interface View {
	/**
	 * this method set the object MenuManager
	 * @param menu
	 */
	void setMenu(MenuManager menu);
	/**
	 * this method return the object MenuManager
	 * @return
	 */
	MenuManager getMenuManager();
	/**
	 * this method return the list of the avatar name
	 * @return
	 */
	List<String> getListAvatarName();

	/**
	 * this method return the list of the Avatar images
	 * @return
	 */
	List<JLabel> getImagesAvatarList();
	/**
	 * this method return the list of the Gender images
	 * @return
	 */
	List<JLabel> getImagesGenderList();
	
	/**
	 * getter for this view
	 * @return
	 */
	View getView();
}
