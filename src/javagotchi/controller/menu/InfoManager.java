package javagotchi.controller.menu;

import java.util.List;

import javagotchi.model.Javagotchi;
import javagotchi.model.information.Information;

public interface InfoManager {
	public void writeOnFile(List<Javagotchi> javagotchi);

	public void writeNewInfoFile();

	public List<Javagotchi> resumeFile();
}
