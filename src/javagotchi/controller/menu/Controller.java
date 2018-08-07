package javagotchi.controller.menu;

import java.awt.event.ActionListener;
import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.view.menu.MenuManager;
import javagotchi.view.menu.View;

public interface Controller {
	void setUserAvatarChoices(String name, Avatar avatar, Gender gender);

	InfoManager getInfoManager();

	void registerView(View v);

	void addAvatarToList(final Javagotchi javagotchi);

	List<Javagotchi> getListJavagotchi();

	List<String> getListUnavatarAvailable();

	void deleteAvatar(String element);

	void resumeFile();
	
	ActionListener getGetOlder();

	void writeOnFile();
	
	boolean checkName(String name);

	void setInfoManager(InfoManager infoManager);
}
