package javagotchi.view.menu;

import java.util.List;

import javax.swing.JLabel;

public interface View {
    void setMenu(MenuManager menu);
	MenuManager getMenuManager();
	public List<JLabel> getImagesList();
	List<String> getListAvatarName();
}
