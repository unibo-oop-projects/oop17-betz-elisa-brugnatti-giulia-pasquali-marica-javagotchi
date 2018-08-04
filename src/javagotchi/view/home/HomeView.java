package javagotchi.view.home;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javagotchi.JVApplication;
import javagotchi.controller.home.HomeController;
import javagotchi.model.Javagotchi;

public class HomeView extends Application{

	private final HomeController homecontroller;
	
	public HomeView(HomeController homecontroller) {
		this.homecontroller = homecontroller;
	}

	@Override
	public void init() {
		homecontroller.setName();
		homecontroller.setGenderImage();
		homecontroller.setAvatarAppearance();
		homecontroller.updateBars();
		homecontroller.updateAge();
		homecontroller.setTimers();
		homecontroller.startTimers();
	}
	
	public final void start(Stage stage) {
		//setting default close operations
		EventHandler<WindowEvent> close = e -> {
			homecontroller.stopTimers();
			JVApplication.stop();
		};
		stage.setOnCloseRequest(close);

		//loading the fxml file
		FXMLLoader loader = new FXMLLoader();
		loader.setLocation(getClass().getResource("home.fxml"));
		loader.setController(this.homecontroller);
		this.homecontroller.setRoot(loader);

		//starting the GUI
		Scene scene = new Scene(homecontroller.getRoot());
		stage.setScene(scene);
		this.init();
		stage.show();
	}

	public static final void show(final Javagotchi javagotchi) {
			HomeController homecontroller = new HomeController(javagotchi);
			HomeView homeview = new HomeView(homecontroller);
			Stage stage = new Stage();
			homeview.start(stage);
	}
	
	
}
