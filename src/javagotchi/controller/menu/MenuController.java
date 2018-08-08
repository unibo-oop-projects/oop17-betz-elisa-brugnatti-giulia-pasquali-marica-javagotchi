package javagotchi.controller.menu;

import java.awt.event.ActionListener;
import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.view.menu.MenuManager;
import javagotchi.view.menu.View;

public interface MenuController {
	/**
	 * This method set the Javagotchi's fields like the user asked
	 * @param name
	 * @param avatar
	 * @param gender
	 */
	void setUserAvatarChoices(String name, Avatar avatar, Gender gender);
	
	/**
	 * aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
	 * @param v
	 */
	void registerView(View v);
	
	/**
	 * This method return the Javagotchi saved list.
	 * @return
	 */
	List<Javagotchi> getListJavagotchi();
	
	/**
	 * This method return the Avatar's unavailable list.
	 * @return 
	 */
	List<String> getListAvatarUnavailable();
	
	/**
	 *aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
	 * @return
	 */
	ActionListener getGetOlder();
	
	/**
	 * this method check if the naame's textfield is empty, or if it contains anything but not letters.
	 * It returns true if it doesn't and false if it does.
	 * @param name
	 * @return
	 */
	boolean checkName(String name);
	
	/**
	 * this method add an avatar to the list of the Javagotchi saved.
	 * @param javagotchi
	 */
	void addAvatarToList(final Javagotchi javagotchi);
	
	/**
	 *this method delete an avatar to the list of the Javagotchi saved.
	 * @param name
	 */
	void deleteAvatar(String name);
	
	/**
	 * this method ask to the infoManager to resume Javagotchi list previously saved.
	 */
	void resumeFile();
	
	/**
	 * this method ask to the infoManager to write on the file the Javagotchi list in order to save it.
	 */
	void writeOnFile();
	
	/**
	 * this method return the object InfoManger.
	 * @return InfoManager
	 */
	InfoManager getInfoManager();
	
	/**
	 *  this method set the object InfoManger.
	 * @param infoManager
	 */
	void setInfoManager(InfoManager infoManager);

}
