package temptamagotchi;

import Controller.Controller;
import Controller.ControllerImpl;
import Model.Javagotchi;
import Model.JavagotchiImpl;
import View.Menu;
import View.MenuManager;
import View.MenuManagerImpl;
import View.StartMenu;

public class Main {

	public static void main(String[] args) {
		Javagotchi model= new JavagotchiImpl();
		Controller controller = new ControllerImpl();
		MenuManager menuManager= new MenuManagerImpl(controller, model);
		Menu menu= new StartMenu(menuManager);
		menu.show();
		
		System.out.println("Starting Tamagotchi application..."); 
	}

}
