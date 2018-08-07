package javagotchi.controller.menu;

import java.util.List;

import javagotchi.model.Javagotchi;

/**
 * This interface models a manager to save a list of Javagotchi objects on a file in the home directory of the user.
 *  It waits the user choice in order to decide if it must look for an existing file, or create a new one.
 *  If the user choose to resume the file, but it doesn't exist, or it is corrupted it creates a new file.
 */
public interface InfoManager {
	/**
     * Writes the list of Javgotchi passed as argument to user home directory.
     * @param javagotchiList to write on the file
     */
	public void writeOnFile(List<Javagotchi> javagotchiList);
	
	 /**
     * This method simply returns the list of the Javagotchi saved.
     * @return the list of Javagotchi
     * */
	public List<Javagotchi> resumeFile();
	
	 /**
     * This method create a new file, if it not exist, or override it, if it exists
     * */
	void writeNewInfoFile();
}
