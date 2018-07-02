package Controller;

import Model.Avatar;
import Model.Gender;

public interface Controller {
	/*
	 * avvia/ferma il timer
	 * */
	boolean setUserAvatarChoices(String name, Avatar avatar, Gender gender);
	InfoManager getInfoManager();
	Controller getController();
	
}
