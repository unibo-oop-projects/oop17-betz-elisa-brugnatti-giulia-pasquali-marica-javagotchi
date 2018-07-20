package javagotchi.controller;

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
}
