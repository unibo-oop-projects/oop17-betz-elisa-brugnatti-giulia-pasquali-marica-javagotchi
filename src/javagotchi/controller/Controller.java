package javagotchi.controller;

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

	public void addAvatarToList(final Javagotchi javagotchi);

	public List<Javagotchi> getListJavagotchi();

	public List<String> getListUnavatarAvailable();

	public void deleteAvatar(String element);

	void resumeFile();
	
	public ActionListener getGetOlder();
}
