package javagotchi.view;

import javax.swing.event.MenuListener;

import javagotchi.view.menu.MenuManager;

public interface View {
	MenuManager getMenu();
	void setMenu(MenuListener menu);
}
