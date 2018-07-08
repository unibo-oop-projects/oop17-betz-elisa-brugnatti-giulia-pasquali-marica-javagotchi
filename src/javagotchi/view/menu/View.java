package javagotchi.view.menu;

import javax.swing.event.MenuListener;

public interface View {
	MenuManager getMenu();
	void setMenu(MenuListener menu);
}
