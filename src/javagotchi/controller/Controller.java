package javagotchi.controller;

import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.view.View;
import javagotchi.view.menu.MenuManager;

public interface Controller {
	/*
	 * avvia/ferma il timer
	 * */
	void setUserAvatarChoices(String name, Avatar avatar, Gender gender);
	InfoManager getInfoManager();
	MenuManager getMenuManager();
	void registerView(View v);
	
	////////////////////////
	public void addAvatarToList(final Javagotchi javagotchi);
	public List<Javagotchi> getListJavagotchi() ;
	public List<String> getListUnavatarAvailable();
	public void deleteAvatar(String element);
	void resumeFile();
}
