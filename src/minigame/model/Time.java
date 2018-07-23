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
     * @param sec
     *            to reastart
     * @return Time
     */

    Time restart(int sec);

    /**
     * 
     * @return time start
     */
    int getTimeStart();

    /**
     * 
     * @return
     */
    boolean isTimeGame();

    /**
     * 
     * @return
     */
    boolean isTimeStart();

}
