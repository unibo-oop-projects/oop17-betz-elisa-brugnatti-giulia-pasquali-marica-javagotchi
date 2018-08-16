package javagotchi.view.menu;

import javagotchi.controller.menu.MenuController;

public class MenuManagerImpl implements MenuManager {
	private final MenuController controller;
	private final View view;
	private StartMenu startMenu;
	private InitMenu initMenu;
	private MainMenu mainMenu;
	private InfoMenu info;
	private SavedAvatarMenu<?> savedAvatarMenu;
	
	/**
	 * this is the constructor for this class.
	 * @param controller
	 * @param view, controller
	 */
	public MenuManagerImpl(final MenuController controller, final View view) {
		this.view = view;
		this.controller = controller;
		this.startMenu = new StartMenu(this.controller, view);
		this.mainMenu = new MainMenu(this.controller, view);
	}

	@Override
	public final void showStartMenu() {
		this.startMenu.show();
	}

	@Override
	public final void showInitMenu() {
		this.initMenu = new InitMenu(controller, view);
		this.initMenu.show();
	}

	@Override
	public final void showMainMenu() {
		this.mainMenu.show();
	}

	@Override
	public final void showSavedAvatarMenu() {
		this.savedAvatarMenu = new SavedAvatarMenu<Object>(controller, view);
		this.savedAvatarMenu.show();
	}

	@Override
	public final void showInfoMenu() {
		this.info = new InfoMenu(controller, view);
		this.info.show();
	}
}
