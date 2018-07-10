package javagotchi.view.menu;

import javagotchi.controller.Controller;
import javagotchi.model.Javagotchi;

public class MenuManagerImpl implements MenuManager{
	private final Controller controller;
	private final Javagotchi model;
	private StartMenu startMenu;
	private InitMenu initMenu;
	private MainMenu mainMenu;
	private InfoMenu info;
	private SavedAvatarMenu savedAvatarMenu;
	
	public MenuManagerImpl(final Controller controller, final Javagotchi model) {
		this.controller = controller;
		this.model =model;
        this.startMenu = new StartMenu(this);
        this.mainMenu = new MainMenu(this);
        
        // this.info = new InfoMenu(this, controller);
    }
	
	@Override
	public void showStartMenu() {
		this.startMenu.show();
	}

	@Override
	public void showInfoMenu() {
		this.info = new InfoMenu(controller);
		this.info.show();
	}

	@Override
	public void showInitMenu() {
		this.initMenu = new InitMenu(this, controller);
		this.initMenu.show();
	}
	@Override
	public void showMainMenu() {
		this.mainMenu.show();	
	}
	
	@Override
	public void showSavedAvatarMenu() {
		this.savedAvatarMenu = new SavedAvatarMenu(this, controller);
		this.savedAvatarMenu.show();	
	}
	@Override
	public void showGuideMenu() {
		// TODO Auto-generated method stub
	}
}
