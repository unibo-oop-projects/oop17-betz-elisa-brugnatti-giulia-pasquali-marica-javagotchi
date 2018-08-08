package javagotchi.controller.home;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.model.Javagotchi;
import javagotchi.view.menu.SavedAvatarMenu;

public interface HomeController {

	Stage getStage();
	
	Pane getRoot();
	
	Timers getTimers();
	
	Javagotchi getJavagotchi();
	
	void back();
	
	void setRoot(FXMLLoader loader);
	
	void updateBars();
	
	void updateAge();
	
	void checkLiveness() throws DeathException;
	
	void init();

	SavedAvatarMenu<?> getPreviousPage();
	
}
