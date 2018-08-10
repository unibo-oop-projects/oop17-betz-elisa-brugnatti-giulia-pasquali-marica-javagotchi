package minigame.controller.file;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import minigame.model.Score;
import minigame.view.component.GameButton;

/**
 * 
 * @author maric
 *
 */
public interface SavedData {

	/**
	 * 
	 * @return
	 */
	String getSaveGame();

	/**
	 * 
	 * @return
	 */
	boolean existFileSaveGame();
	
	/**
	 * 
	 * @param score 
	 * @param gameButtons 
	 * @param sec 
	 */
	void writeGame(Score score, List<GameButton> gameButtons, int sec);
	
	/**
	 * 
	 * @return 
	 */
	List<Object> readGameSaved();

	/**
	 * 
	 */
	void deleteGameSaved();
	
	/**
	 * 
	 * @return path of file best score
	 */
	String getFileBestScore();

	/**
	 * 
	 * @return true if file of best score exist
	 */
	boolean existFileBestScore();

	/**
	 * 
	 * @return map
	 */
	Map<String, Integer> readBestScore();
	
}
