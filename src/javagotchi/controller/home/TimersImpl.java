package javagotchi.controller.home;

import javax.swing.Timer;
import javagotchi.controller.home.Timers;
import javagotchi.model.Javagotchi;

public class TimersImpl implements Timers {

	private static final int DROP_CLEANLINESS_DELAY = 9000; // milliseconds
	private static final int DROP_ENERGY_DELAY = 10000; // milliseconds
	private static final int DROP_HUNGER_DELAY = 7000; // milliseconds
	private static final int UPDATE_AGE_DELAY = 6000; // milliseconds
	
	private final Timer dropCleanlinessTimer;
	private final Timer dropEnergyTimer;
	private final Timer dropHungerTimer;
	private final Timer updateAgeTimer;
	private final Javagotchi javagotchi;
	private final HomeController homecontroller;
	
	public TimersImpl(final Javagotchi javagotchi, final HomeController homecontroller) {
		this.javagotchi = javagotchi;
		this.homecontroller = homecontroller;

		dropCleanlinessTimer = new Timer(DROP_CLEANLINESS_DELAY, e -> { 
			javagotchi.getNeeds().getCleanliness().reduce();
			homecontroller.updateBars();
			try {
				homecontroller.checkLiveness();
			} catch (DeathException deathExc) {
				deathExc.manage();
			}
		});
		dropEnergyTimer = new Timer(DROP_ENERGY_DELAY, e -> {
			javagotchi.getNeeds().getEnergy().reduce();
			homecontroller.updateBars();
			try {
				homecontroller.checkLiveness();
			} catch (DeathException deathExc) {
				deathExc.manage();
			}
		});
		dropHungerTimer = new Timer(DROP_HUNGER_DELAY, e -> {
			javagotchi.getNeeds().getHunger().reduce();
			homecontroller.updateBars();
			try {
				homecontroller.checkLiveness();
			} catch (DeathException deathExc) {
				deathExc.manage();
			}
		});
		updateAgeTimer = new Timer(UPDATE_AGE_DELAY, e -> {
			javagotchi.getInformation().getOlder();	
			homecontroller.updateAge();
		});
	}
	
	public void start() {
		dropCleanlinessTimer.start();
		dropEnergyTimer.start();
		dropHungerTimer.start();
		updateAgeTimer.start();
	}
	
	public void stop() {
		dropCleanlinessTimer.stop();
		dropEnergyTimer.stop();
		dropHungerTimer.stop();
		updateAgeTimer.stop();
	}

}
