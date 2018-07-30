package javagotchi.view.menu;

import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import javagotchi.model.information.Avatar;

public interface View {
	void setMenu(MenuManager menu);

	MenuManager getMenuManager();

	public List<JLabel> getImagesList();

	List<String> getListAvatarName();
	
	public void startTimer(Avatar avatar);
}
