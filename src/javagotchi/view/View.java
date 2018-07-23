package javagotchi.view;

import javagotchi.view.menu.MenuManager;

public interface View {
    MenuManager getMenu();
    void setMenu(MenuManager menu);
}
