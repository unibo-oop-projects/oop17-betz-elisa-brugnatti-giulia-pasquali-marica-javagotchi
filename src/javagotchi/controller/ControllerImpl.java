package javagotchi.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.model.information.Information;
import javagotchi.view.View;
import javagotchi.view.menu.MenuManager;


public class ControllerImpl implements Controller{
	private static final ControllerImpl SINGLETON = new ControllerImpl();
	private static final int MAXLENGHTNAME = 15;
	private Javagotchi model;
	private InfoManager infoManager;
	private MenuManager menuManager;
	private Collection<View> views;
	private List<Information> listInformation;
	
	public ControllerImpl() {
		//this.views = Collections.synchronizedCollection(new LinkedList<>());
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

    public void registerView(final View v) {
        views.add(v);
     }

    boolean checkName(String name){
    	if(!name.isEmpty() || name.length()<MAXLENGHTNAME) {
    		return true;
		} else {
			return false;
		}
    }

    @Override
	public void setUserAvatarChoices(String name, Avatar avatar, Gender gender) {
		if(this.checkName(name)) {
			model = new JavagotchiImpl();
			model.setInfo(name, gender, avatar);
			Information information = model.getInfo();
			infoManager.writeOnFile(information);
		}
	}

	@Override
	public Controller getController() {
		return this;
	}

	@Override
	public InfoManager getInfoManager() {
		return this.infoManager;
	}
	
}
