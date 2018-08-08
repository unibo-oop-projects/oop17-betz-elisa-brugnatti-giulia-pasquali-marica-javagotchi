package javagotchi.view.home;

import java.io.IOException;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javagotchi.controller.home.Timers;

public class Tutorial {
	
	private static final int LAST_PAGE = 6;
	private static final int FIRST_PAGE = 1;
	
	private int page;
	private final Timers timers;
	private final Stage stage;
	private Scene scene;
	@FXML
	private Pane pane;
	@FXML
	private Button nextBtn;
	@FXML
	private Button backToGameBtn;
	@FXML
	private ImageView tutorialImg;
	
	public Tutorial(final Timers timers) {
		this.timers = timers;
		this.page = FIRST_PAGE;
		this.stage = new Stage();
	}
	
	@FXML
	private void backToGame() {
		stage.close();
		timers.start();
	 }

	@FXML
	private void nextPage() {
		this.page++;
		if (this.page < LAST_PAGE) {
			Image image = new Image(getClass().getResource("/tutorial" + page + ".png").toExternalForm());
			this.tutorialImg.setImage(image);
		} else if (this.page == LAST_PAGE) {
			Image image = new Image(getClass().getResource("/tutorial" + page + ".png").toExternalForm());
			this.tutorialImg.setImage(image);
			this.nextBtn.setDisable(true);
		}
	}

	public final void start() {
		//stopping javagotchi's timers
		this.timers.stop();

		//loading fxml file
		final FXMLLoader loader = new FXMLLoader();
		loader.setLocation(getClass().getResource("/tutorial.fxml"));
		loader.setController(this);
		try {
			this.pane = loader.load();
		} catch (IOException e) {
			e.printStackTrace();
		}

		//setting and showing the tutorial
		this.nextBtn.setGraphic(new ImageView(this.getClass().getResource("/arrow.png").toString()));
		this.scene = new Scene(this.pane);
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
	}
}
