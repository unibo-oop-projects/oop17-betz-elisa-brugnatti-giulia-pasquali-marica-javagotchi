package minigame.model;
/**
 * 
 * @author maric
 *
 */
public interface Time {

    /**
     * Beginning of the actual game.
     */
    void start();

    /**
     * 
     * @return seconds passed
     */
    int getSeconds();

    /**
     * 
     */
    void stopTimer();

    /**
     * 
     * @param sec to reastart
     */

    void restart(int sec);
}
