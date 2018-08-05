package javagotchi.controller.home;

import java.io.IOException;

import javax.swing.Timer;

import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

public interface HomeController {

	Stage getStage();
	
	Pane getRoot();
	
	void setRoot(FXMLLoader loader);
	
	void startTimers();
	
	void stopTimers();
	
	void init();
	
}
