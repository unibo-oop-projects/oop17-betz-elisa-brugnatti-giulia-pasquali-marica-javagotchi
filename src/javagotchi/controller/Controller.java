package javagotchi.controller;

import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

public interface Controller {
	/*
	 * avvia/ferma il timer
	 * */
    
	boolean setUserAvatarChoices(String name, Avatar avatar, Gender gender);
	
	InfoManager getInfoManager();
	
	Controller getController();
	
}
