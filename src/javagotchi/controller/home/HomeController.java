package javagotchi.controller.home;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.view.menu.SavedAvatarMenu;

public interface HomeController {

	Stage getStage();
	
	Pane getRoot();
	
	Timers getTimers();
	
	void setRoot(FXMLLoader loader);
	
	void updateBars();
	
	void updateAge();
	
	void checkLiveness();
	
	void init();

	SavedAvatarMenu<?> getPreviousPage();
	
}
