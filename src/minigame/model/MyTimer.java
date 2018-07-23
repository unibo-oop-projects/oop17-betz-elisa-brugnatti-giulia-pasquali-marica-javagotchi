package minigame.model;

import java.util.Timer;
import java.util.TimerTask;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;

/**
 * 
 */
public class MyTimer implements Time {

    /**
     * 
     */
    private static final int TIME_START = 5;
    private static final Controller CONTROLLER = ControllerMiniGame.getInstance();
    private static int seconds;

    private Timer timer = new Timer();;

    /**
     * 
     */
    public MyTimer() {
        seconds = TIME_START;
    }

    /**
     * 
     * @param secondsStart
     *            seconds start
     */
    public MyTimer(final int secondsStart) {
        seconds = secondsStart;
    }

    private TimerTask timeTask = new TimerTask() {
        @Override
        public void run() {
            if (!isStop()) {
                seconds--;
                Controller.log("Sec: " + seconds);

                javax.swing.SwingUtilities.invokeLater(() -> {
                    CONTROLLER.setTimeLabel();
                });

            } else {
                CONTROLLER.endGame();
            }
        };
    };

    private boolean isStop() {
        return seconds <= 0;
    }

    /**
     * 
     */
    public void start() {
        try {
            timer.scheduleAtFixedRate(timeTask, 1000, 1000);
        } catch (IllegalStateException ex) {
        }
    }

    /**
     * 
     */
    public void stopTimer() {
        timer.cancel();
        timer.purge();
    }

    /**
     * @param sec
     *            seconds from which to start again
     * @return Time
     */
    public Time restart(final int sec) {
        final Time timer = new MyTimer(sec);
        CONTROLLER.setTime(timer);
        return timer;
    }

    /**
     * 
     * @return seconds
     */
    public int getSeconds() {
        return seconds;
    }

    /**
     * 
     * @return time start
     */
    @Override
    public int getTimeStart() {
        return TIME_START;
    }

    /**
     * 
     */
    @Override
    public boolean isTimeGame() {
        return seconds < TIME_START && seconds > 0;
    }

    /**
     * 
     */
    @Override
    public boolean isTimeStart() {
        return seconds == TIME_START;
    }

}
