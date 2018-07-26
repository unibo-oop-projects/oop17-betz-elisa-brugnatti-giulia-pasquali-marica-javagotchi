package minigame.model;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import minigame.controller.ControllerMini;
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

	private static final ControllerMini CONTROLLER = MiniGame.getControllerMiniGame();
	private final Timer timer = new Timer();

	/**
	 * 
	 */
	public TimeImpl() {
		seconds = TIME_START;
	}

	private TimeImpl(final int secondsStart) {
		seconds = secondsStart;	
	}
	
	private final TimerTask timeTask = new TimerTask() {
		@Override
		public void run() {
			if (!isStop()) {
				seconds--;
				ControllerMini.log("Sec: " + seconds);

				CONTROLLER.updateTimeGui(seconds);

			} else {
				CONTROLLER.endGame();
			}
		};
	};
	
	private boolean isStop() {
		return seconds <= 0;
	}

	@Override
	public final void start() {
		try {
			timer.scheduleAtFixedRate(timeTask, 1000, 1000);
		} catch (IllegalStateException ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public final void stopTimer() {
		timer.cancel();
		timer.purge();
	}

	@Override
	public final Time restart() {
		return new TimeImpl(seconds);
	}

	@Override
	public final int getSeconds() {
		return seconds;
	}

	@Override
	public final int getTimeStart() {
		return TIME_START;
	}

	@Override
	public final boolean isTimeGame() {
		return seconds < TIME_START && seconds > 0;
	}

	@Override
	public final boolean isTimeStart() {
		return seconds == TIME_START;
	}

	@Override
	public final void addTime() {
		seconds += INC;
		if (seconds > TIME_START) {
			seconds = TIME_START;
		}
		CONTROLLER.updateTimeGui(seconds);
	}

	@Override
	public final boolean isTimeToAddTime() {
		return new Random().nextInt(TIME_START - 1) + 1 == seconds;
	}
}

