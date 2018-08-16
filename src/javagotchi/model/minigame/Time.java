package javagotchi.model.minigame;

/**
 * 
 * @author marica
 *
 */
public interface Time extends java.io.Serializable {

    /**
     * Default start second.
     */
    int TIME_START = 15;

    /**
     * Starts the timer.
     */
    void start();

    /**
     * Gets Seconds.
     * 
     * @return seconds passed
     */
    int getSeconds();

    /**
     * Stops timer.
     */
    void stopTimer();

    /**
     * Creates a new timer with the seconds of a previous timer.
     * 
     * @return timer with the seconds of a previous timer
     */
    Time restart();

    /**
     * Indicates if passed second is in in range [0, TIME_START].
     * 
     * @return true if the seconds is in range [0, TIME_START]
     */
    boolean isTimeGame();

    /**
     * Add a Bonus of 3 seconds.
     */
    void addTime();

}
