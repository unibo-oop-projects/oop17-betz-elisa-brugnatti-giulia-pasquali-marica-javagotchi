package javagotchi.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.information.Information;
import javagotchi.view.View;
import javagotchi.view.menu.MenuManager;
import javagotchi.view.menu.MenuManagerImpl;
import javagotchi.view.menu.ViewImpl;

public class ControllerImpl implements Controller {

    private static final ControllerImpl SINGLETON = new ControllerImpl();
    private static final int MAXLENGHTNAME = 15;
    private Javagotchi model;
    private InfoManager infoManager;
    private MenuManager menuManager;
    private Collection<View> views;
    private List<Information> listInformation;

    public ControllerImpl() {
        this.views = Collections.synchronizedCollection(new LinkedList<>());    //se Eli non la usa sta cosa della collezione di View è inutile
        this.listInformation = new ArrayList<>();
        infoManager = new InfoManagerImpl();
    }

    public MenuManager getMenuManager() {
       for (View view: this.views) {
            this.menuManager = view.getMenu();
            if (this.menuManager != null) {
                break;
            }
        }
        return this.menuManager;
    }

    boolean checkName(String name) {
        if (!name.equals(null) || name.length() < MAXLENGHTNAME) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void setUserAvatarChoices(String name, Avatar avatar, Gender gender) {
        if (this.checkName(name)) {
            model = new JavagotchiImpl();
            model.setInfo(name, gender, avatar);
            infoManager.addAvatarToList(model);
        } else {
        }
    }

    public static ControllerImpl getControllerImpl() {
        return SINGLETON;
    }

    @Override
    public InfoManager getInfoManager() {
        return this.infoManager;
    }

    @Override
    public void registerView(final View v) {
       views.add(v);
    }
}
