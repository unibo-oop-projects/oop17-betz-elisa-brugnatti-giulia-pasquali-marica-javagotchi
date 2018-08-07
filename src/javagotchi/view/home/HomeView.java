package javagotchi.view.home;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javagotchi.JVApplication;
import javagotchi.controller.home.HomeController;
import javagotchi.controller.home.HomeControllerImpl;
import javagotchi.model.Javagotchi;
import javagotchi.view.menu.SavedAvatarMenu;

public class HomeView extends Application{

	private final HomeController homecontroller;
	
	public HomeView(final HomeController homecontroller) {
		super();
		this.homecontroller = homecontroller;
	}
	
	public final void start(final Stage stage) {
		//setting default close operations
		final EventHandler<WindowEvent> close = e -> {
			homecontroller.getTimers().stop();
			homecontroller.getPreviousPage().getController().writeOnFile();
			JVApplication.stop();
		};
		stage.setOnCloseRequest(close);

		//loading the fxml file
		final FXMLLoader loader = new FXMLLoader();
		loader.setLocation(getClass().getResource("/home.fxml"));
		loader.setController(this.homecontroller);
		this.homecontroller.setRoot(loader);

		//starting the GUI
		final Scene scene = new Scene(homecontroller.getRoot());
		stage.setScene(scene);
		stage.setResizable(false);
		homecontroller.init();
		stage.show();
	}

	public static final void show(final Javagotchi javagotchi, final SavedAvatarMenu<?> previousPage) {
			final HomeController homecontroller = new HomeControllerImpl(javagotchi, previousPage);
			final HomeView homeview = new HomeView(homecontroller);
			homeview.start(homecontroller.getStage());
	}
}

