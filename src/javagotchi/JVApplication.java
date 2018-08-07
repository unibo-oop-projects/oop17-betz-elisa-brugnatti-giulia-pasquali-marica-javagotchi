package javagotchi;

import javax.swing.SwingUtilities;

import javagotchi.controller.menu.MenuController;
import javagotchi.controller.menu.MenuControllerImpl;
import javagotchi.view.menu.View;
import javagotchi.view.menu.ViewImpl;

public class JVApplication {

	public static void main(final String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
		    @Override
		    public void run() {
		    	MenuController controller = MenuControllerImpl.getControllerImpl();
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
