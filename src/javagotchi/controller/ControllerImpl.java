package javagotchi.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javagotchi.view.menu.MenuManager;
import javagotchi.view.menu.MenuManagerImpl;
import javagotchi.view.menu.View;
import javagotchi.view.menu.ViewImpl;

public class ControllerImpl implements Controller {

	private static final ControllerImpl SINGLETON = new ControllerImpl();
	private Javagotchi model;
	private InfoManager infoManager;
	private MenuManager menuManager;
	private View view;
	private int index;
	private List<String> avatarUnavailable;		
	private List<Javagotchi> listJavagotchi;
	
	public ControllerImpl() {	
		this.listJavagotchi = new ArrayList<>();
		this.avatarUnavailable = new ArrayList<>();
		infoManager = new InfoManagerImpl();
	}
	
    @Override
	public void setUserAvatarChoices(String name, Avatar avatar, Gender gender) {
		model = new JavagotchiImpl();
		model.setInfo(name, gender, avatar);
		view.startTimer(avatar);
		this.addAvatarToList(model);
		this.model.getInformation().getOlder();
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
       //views.add(v);
    	view=v;
    }
    
    @Override
    public final List<Javagotchi> getListJavagotchi() {
  		return listJavagotchi;
  	}
    
    @Override
  	 public final List<String> getListUnavatarAvailable(){
     	return this.avatarUnavailable;
     }
  	 
  	//AGGIUNTA DI UN AVATAR ALLA LISTA 
    @Override
     public final void addAvatarToList(final Javagotchi javagotchi) {
     	this.listJavagotchi.add(javagotchi);
     	this.avatarUnavailable.add(javagotchi.getInformation().getAvatar().toString());
     	writeOnFile();
     }
    
    @Override
     public final void writeOnFile() {
    	 this.getInfoManager().writeOnFile(listJavagotchi);
     }
    
     //ELIMINAZIONE DI UN AVATAR DALLA LISTA (NON DAL FILE)
    @Override
     public void deleteAvatar(String element) {
     	this.listJavagotchi.forEach(l->{
     		if(l.getInformation().getName().equalsIgnoreCase(element)) {
     			index= this.listJavagotchi.indexOf(l);
     		}
     	});
     	this.listJavagotchi.remove(index);
     	this.avatarUnavailable.remove(index);
     }

	@Override
	public void resumeFile() {
		this.listJavagotchi= this.infoManager.resumeFile();
		this.listJavagotchi.forEach(l -> {
			this.avatarUnavailable.add(l.getInformation().getAvatar().toString());
			this.view.startTimer(l.getInformation().getAvatar());
		});
	}
	
	private final ActionListener getOlder = new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent evt) {
			listJavagotchi.forEach(e->{
				e.getInformation().getOlder();
			});
		}	
	};
	
	@Override
	public final ActionListener getGetOlder() {
		return getOlder;
	}
}