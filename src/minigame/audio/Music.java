package minigame.audio;

/**
 * 
 * @author maric
 *
 */
public interface Music {

	/**
	 * 
	 */
	void startAudio();
	/**
	 * 
	 */
	void stopAudio();

	/**
	 * @return true if Music is running
	 */
	boolean isOn();
	
	/**
	 * 
	 */
	void closeAudio();
}
