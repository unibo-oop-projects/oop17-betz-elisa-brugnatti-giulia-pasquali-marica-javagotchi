package javagotchi.controller.menu;

import java.awt.event.ActionListener;
import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.view.menu.MenuManager;
import javagotchi.view.menu.View;

public interface MenuController {
	
	void setUserAvatarChoices(String name, Avatar avatar, Gender gender);

	void registerView(View v);

	List<Javagotchi> getListJavagotchi();

	List<String> getListUnavatarAvailable();
	
	/**
	 * 
	 * @return
	 */
	ActionListener getGetOlder();
	
	/**
	 * 
	 * @param name
	 * @return
	 */
	boolean checkName(String name);
	
	/**
	 * 
	 * @param javagotchi
	 */
	void addAvatarToList(final Javagotchi javagotchi);
	
	/**
	 *
	 * @param name
	 */
	void deleteAvatar(String name);
	
	/**
	 * 
	 */
	void resumeFile();
	
	/**
	 * 
	 */
	void writeOnFile();
	
	/**
	 * 
	 * @return InfoManager
	 */
	InfoManager getInfoManager();
	
	/**
	 * 
	 * @param infoManager
	 */
	void setInfoManager(InfoManager infoManager);

}
