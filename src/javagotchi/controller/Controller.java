package javagotchi.controller;

import javagotchi.model.Avatar;
import javagotchi.model.Gender;

public interface Controller {
	/*
	 * avvia/ferma il timer
	 * */
	boolean setUserAvatarChoices(String name, Avatar avatar, Gender gender);
	InfoManager getInfoManager();
	Controller getController();
	
}
