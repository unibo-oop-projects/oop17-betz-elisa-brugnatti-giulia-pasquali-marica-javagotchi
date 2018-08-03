package javagotchi.view.menu;

import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import javagotchi.model.information.Avatar;

public interface View {
	void setMenu(MenuManager menu);

	MenuManager getMenuManager();

	List<String> getListAvatarName();
	
	void startTimer(Avatar avatar);

	List<JLabel> getImagesAvatarList();

	List<JLabel> getImagesGenderList();
}
