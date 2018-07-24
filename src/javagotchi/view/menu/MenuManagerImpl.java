package javagotchi.view.menu;

import java.util.List;

import javax.swing.JLabel;

import javagotchi.controller.Controller;
import javagotchi.model.Javagotchi;

public class MenuManagerImpl implements MenuManager {
    private final Controller controller;
    private final Javagotchi model;
    private final View view;
    private StartMenu startMenu;
    private InitMenu initMenu;
    private MainMenu mainMenu;
    private InfoMenu info;
    private SavedAvatarMenu savedAvatarMenu;
    private FreePetMenu freePetMenu;
    

    public MenuManagerImpl(final Controller controller, final Javagotchi model, final View view) {
    	this.view= view;
        this.controller = controller;
        this.model = model;
        this.startMenu = new StartMenu(this.controller, view);
        this.mainMenu = new MainMenu(this.controller, view);
    }
    
    @Override
    public void showStartMenu() {
        this.startMenu.show();
    }

	@Override
	public void showInitMenu() {
		this.initMenu = new InitMenu(controller, view);
		this.initMenu.show();
	}
	
	@Override
	public void showMainMenu() {
		this.mainMenu.show();	
	}
	
	@Override
	public void showSavedAvatarMenu() {
		this.savedAvatarMenu = new SavedAvatarMenu(controller, view);
		this.savedAvatarMenu.show();	
	}
	@Override
	public void showGuideMenu() {
		// TODO Auto-generated method stub
	}

	@Override
	public void showFreePetMenu() {
		this.freePetMenu = new FreePetMenu(controller, view);
		this.freePetMenu.show();
	}

	@Override
	public void showInfoMenu() {
		this.info = new InfoMenu(controller, view);
		this.info.show();
	}
}
