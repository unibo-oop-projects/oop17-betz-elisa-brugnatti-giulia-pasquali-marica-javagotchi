package javagotchi.controller.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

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
	private List<String> avatarUnavailable;
	private List<Javagotchi> listJavagotchi;
	
	public ControllerImpl() {	
		this.listJavagotchi = new ArrayList<>();
		this.avatarUnavailable = new ArrayList<>();
		infoManager = new InfoManagerImpl();
	}
	
    @Override
	public void setUserAvatarChoices(String name, Avatar avatar, Gender gender) {
		model = new JavagotchiImpl(name, gender, avatar);
		//model.setInfo(name, gender, avatar);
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
    public void setInfoManager(InfoManager infoManager) {
        this.infoManager = infoManager;
    }

    @Override
    public void registerView(final View v) {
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
    
     //ELIMINAZIONE DI UN AVATAR DALLA LISTA
    @Override
     public void deleteAvatar(String element) {
    	IntStream.range(0, listJavagotchi.size()).filter(i -> listJavagotchi.get(i).getInformation().getName().equalsIgnoreCase(element)).boxed().findFirst().map(i -> listJavagotchi.remove((int)i));
    	writeOnFile();
    }
    
    @Override
    public final void writeOnFile() {
   	 this.getInfoManager().writeOnFile(listJavagotchi);
    }

	@Override
	public void resumeFile() {
		this.listJavagotchi = this.infoManager.resumeFile();
		this.listJavagotchi.stream().forEach(l->this.avatarUnavailable.add(l.getInformation().getAvatar().toString()));
		this.listJavagotchi.stream().forEach(l->this.view.startTimer(l.getInformation().getAvatar()));
	}
	
	private final ActionListener getOlder = new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent evt) {
			listJavagotchi.stream().forEach(e -> e.getInformation().getOlder());
		}	
	};
	
	public boolean checkName(String name) {// controlla se il textField del nome del avatar è vuoto o contiene caratteri diversi da lettere
		String firstName = "";
		firstName = name;
		return ((firstName.equals("")  ? false : true) && firstName.chars().allMatch(Character::isLetter));
	}
	
	@Override
	public final ActionListener getGetOlder() {
		return getOlder;
	}
}