package minigame.model;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import minigame.controller.Controller;
import minigame.main.MiniGame;

/**
 * 
 */
public class TimeImpl implements Time {

	/**
	 * 
	 */
	private static final int TIME_START = 15;
	private static final int INC = 3;
	private static int seconds;

	private Timer timer = new Timer();;

	/**
	 * 
	 */
	public TimeImpl() {
		seconds = TIME_START;
	}

	/**
	 * 
	 * @param secondsStart
	 *            seconds start
	 */
	public TimeImpl(final int secondsStart) {
		seconds = secondsStart;	
	}
	
	private TimerTask timeTask = new TimerTask() {
		@Override
		public void run() {
			if (!isStop()) {
				seconds--;
				Controller.log("Sec: " + seconds);

				MiniGame.CONTROLLER.updateTimeGui(seconds);

			} else {
				MiniGame.CONTROLLER.endGame();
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
	 * @return Time
	 */
	public Time restart() {
		return new TimeImpl(seconds);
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
	
	/**
	 * 
	 */
	@Override
	public void addTime() {
		seconds += INC;
		if (seconds > TIME_START) {
			seconds = TIME_START;
		}
		MiniGame.CONTROLLER.updateTimeGui(seconds);
	}

	/**
	 * 
	 */
	@Override
	public boolean isTimeToAddTime() {
		return new Random().nextInt(TIME_START - 1) + 1 == seconds;
	}
}

