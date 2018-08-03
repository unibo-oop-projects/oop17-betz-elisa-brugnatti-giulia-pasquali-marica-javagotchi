package javagotchi;

import javax.swing.SwingUtilities;

import javagotchi.controller.Controller;
import javagotchi.controller.ControllerImpl;
import javagotchi.view.menu.View;
import javagotchi.view.menu.ViewImpl;

public class Application {

	public static void main(final String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
		    @Override
		    public void run() {
		    	Controller controller = ControllerImpl.getControllerImpl();
				View view = new ViewImpl(controller);
				controller.registerView(view);
				view.getMenuManager().showStartMenu();
				System.out.println("Starting Tamagotchi application...");
		    }
		});
	}
}
