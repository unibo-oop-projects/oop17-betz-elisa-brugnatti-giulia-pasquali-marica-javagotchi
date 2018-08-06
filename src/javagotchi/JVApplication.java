package javagotchi;

import javax.swing.SwingUtilities;

import javagotchi.controller.menu.Controller;
import javagotchi.controller.menu.ControllerImpl;
import javagotchi.view.menu.View;
import javagotchi.view.menu.ViewImpl;

public class JVApplication {

	public static void main(final String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
		    @Override
		    public void run() {
		    	Controller controller = ControllerImpl.getControllerImpl();
				View view = new ViewImpl<Object, Object>(controller);
				controller.registerView(view);
				view.getMenuManager().showStartMenu();
				System.out.println("Starting Tamagotchi application...");
		    }
		});
	}
	
	public static void stop() {
		System.exit(0);
	}
}
