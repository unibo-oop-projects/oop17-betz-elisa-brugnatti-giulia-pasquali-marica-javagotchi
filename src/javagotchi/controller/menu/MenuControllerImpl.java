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

public class MenuControllerImpl implements MenuController {
	private static final MenuControllerImpl SINGLETON = new MenuControllerImpl();
	private Javagotchi model;
	private InfoManager infoManager;
	private MenuManager menuManager;
	private View view;
	private List<String> avatarUnavailable;
	private List<Javagotchi> listJavagotchi;
	
	/**
	 * this is the constructor for this class
	 */
	public MenuControllerImpl() {	
		this.listJavagotchi = new ArrayList<>();
		this.avatarUnavailable = new ArrayList<>();
		infoManager = new InfoManagerImpl();
	}
	
    @Override
	public final void setUserAvatarChoices(final String name, final Avatar avatar, final Gender gender) {
		model = new JavagotchiImpl(name, gender, avatar);
		view.startTimer(avatar);
		this.addAvatarToList(model);
		this.model.getInformation().getOlder();
	}
    
    /**
     * it returns a single instance of this class
     * @return MenuController
     */
    public static MenuControllerImpl getControllerImpl() {
        return SINGLETON;
    }

    @Override
	public final InfoManager getInfoManager() {
        return this.infoManager;
    }
    
    @Override
	public final void setInfoManager(final InfoManager infoManager) {
        this.infoManager = infoManager;
    }

    @Override
	public final void registerView(final View v) {
    	view = v;
    }
    
    @Override
    public final List<Javagotchi> getListJavagotchi() {
  		return listJavagotchi;
  	}

    @Override
     public final void addAvatarToList(final Javagotchi javagotchi) {
     	this.listJavagotchi.add(javagotchi);
     	this.avatarUnavailable.add(javagotchi.getInformation().getAvatar().toString());
     	writeOnFile();
     }
    
    @Override
	public final void deleteAvatar(final String element) {
    	IntStream.range(0, listJavagotchi.size()).filter(i -> listJavagotchi.get(i).getInformation().getName().equalsIgnoreCase(element)).boxed().findFirst().map(i -> listJavagotchi.remove((int)i));
    	writeOnFile();
    }
    
    @Override
    public final void writeOnFile() {
   	 this.getInfoManager().writeOnFile(listJavagotchi);
    }

	@Override
	public final void resumeFile() {
		this.listJavagotchi = this.infoManager.resumeFile();
		this.listJavagotchi.stream().forEach(l -> this.avatarUnavailable.add(l.getInformation().getAvatar().toString()));
		//this.listJavagotchi.stream().forEach(l -> this.view.startTimer(l.getInformation().getAvatar()));
	}
	
	private final ActionListener getOlder = new ActionListener() {
		@Override
		public void actionPerformed(final ActionEvent evt) {
			listJavagotchi.stream().forEach(e -> e.getInformation().getOlder());
		}	
	};
	/**
	 * this method check if the naame's textfield is empty, or if it contains anything but not letters
	 * @param name , is the string to check
	 * @return true if it does or false if it doesn't 
	 */
	public boolean checkName(final String name) {
		String firstName = "";
		firstName = name;
		return ((firstName.equals("")  ? false : true) && firstName.chars().allMatch(Character::isLetter));
	}
	
	@Override
	public final ActionListener getGetOlder() {
		return getOlder;
	}

	@Override
	public final List<String> getListAvatarUnavailable() {
		return this.avatarUnavailable;
	}

}