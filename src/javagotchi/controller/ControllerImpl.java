package javagotchi.controller;

import java.util.Collection;


import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;
import javagotchi.view.View;
import javagotchi.view.menu.MenuManager;

public class ControllerImpl implements Controller{
	private static final ControllerImpl SINGLETON = new ControllerImpl();
	private static final int MAXLENGHTNAME = 15;
	private Javagotchi model;
	private InfoManager infoManager;
	/*private Avatar avatar;
	private Gender gender;
	private String name;*/
	private MenuManager menuManager;
	private Collection<View> views;

	
	public ControllerImpl() {
		//this.views = Collections.synchronizedCollection(new LinkedList<>());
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
    	if(!name.isEmpty() || name.length()>MAXLENGHTNAME) {
    		return true;
		}else {
			return false;
		}
    }
    
    @Override
	public boolean setUserAvatarChoices(String name, Avatar avatar, Gender gender) {
		if(this.checkName(name)) {
			model= new JavagotchiImpl();
			model.setInfo(name, gender, avatar);
			infoManager = new InfoManagerImpl(model.getInfo());
			infoManager.writeOnFile();
			return true;
		}else {
			return false;
		}
	}
    
	
	@Override
	public Controller getController() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public InfoManager getInfoManager() {
		return this.infoManager;
	}
	
}
