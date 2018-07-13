package minigame.model;

import java.util.Timer;
import java.util.TimerTask;

import minigame.controller.Controller;
import minigame.controller.ControllerMiniGame;

/**
 * 
 */
public class MyTimer implements Time {

    private final ControllerMiniGame controller = ControllerMiniGame.getInstance();
    private static int seconds;

    private Timer timer;

    /**
     * 
     * @param secondsStart
     *            seconds start
     */
    public MyTimer(final int secondsStart) {
        seconds = secondsStart;
        timer = new Timer();
    }

    private TimerTask timeTask = new TimerTask() {
        @Override
        public void run() {
            if (!isStop()) {
                seconds--;
                Controller.log("" + seconds);

                javax.swing.SwingUtilities.invokeLater(() -> {
                    controller.setTimeLabel(seconds);
                });

            } else {
                stopTimer();
                controller.createViewGameOver();
            }
        };
    };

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
        controller.setTime(timer);
        return timer;
    }

    /**
     * 
     * @return seconds
     */
    public int getSeconds() {
        return seconds;
    }

    private boolean isStop() {
        return seconds <= 0;
    }

}