package javagotchi.view.home;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

//dividere in avatar, button e progress bar ??? DA VALUTARE

public class HomeView extends Application {
		private ImageView avatar;
		private Button play;
		private Button cure;
		private Button clean;
		private Button sleep;
		private Button feed;
		private Button scold;
		private ProgressBar cleanliness;
		private ProgressBar hunger;
		private ProgressBar happiness;
		private ProgressBar energy;
		private ProgressBar health;
		private ProgressBar discipline;

		public final ImageView getAvatar() {
			return avatar;
		}
		public final ProgressBar getCleanliness() {
			return cleanliness;
		}
		public final ProgressBar getHunger() {
			return hunger;
		}
		public final ProgressBar getHappiness() {
			return happiness;
		}
		public final ProgressBar getEnergy() {
			return energy;
		}
		public final ProgressBar getHealth() {
			return health;
		}
		public final ProgressBar getDiscipline() {
			return discipline;
		}

		public void start(Stage primaryStage) {
			try {
				Pane root = (Pane) FXMLLoader.load(getClass().getResource("home.fxml"));
				Scene scene = new Scene(root, 400, 400);
				scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
				primaryStage.setScene(scene);
				primaryStage.show();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		 /**
	     * Method to launch the view. (ANDRA' CHIAMATO PER FARLA PARTIRE DOPO IL MENU)
	     * 
	     */
		public final void homeLaunch() {
			launch();
		}

	}

	
