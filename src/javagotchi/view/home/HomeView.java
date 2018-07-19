package javagotchi.view.home;
import java.io.File;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javagotchi.model.information.Avatar;

public class HomeView {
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

		public HomeView(final int cleanlinessInitValue, final int disciplineInitValue, 
				final int energyInitValue, final int happinessInitValue,
				final int healthInitValue,  final int hungerInitValue, final Avatar av) {
			cleanliness.setProgress(cleanlinessInitValue);
			discipline.setProgress(disciplineInitValue);
			energy.setProgress(energyInitValue);
			happiness.setProgress(happinessInitValue);
			health.setProgress(healthInitValue);
			hunger.setProgress(hungerInitValue);
			setAvatarImage(av);
		}	

		private void setAvatarImage(final Avatar av) {
			//gestire con eccezione il caso in cui non sia settato l'avatar
			String imgpath = "";
			if (av == Avatar.CAT) {
				imgpath = "cat.gif";
			} else if (av == Avatar.PANDA) {
				imgpath = "panda.gif";
			} else if (av == Avatar.FOX) {
				imgpath = "fox.gif";
			}
			 File file = new File(HomeView.class.getClassLoader().getResource(imgpath).toExternalForm());
			 Image image = new Image(file.toURI().toString());
		     avatar.setImage(image);
		}

	}

	
