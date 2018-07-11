package javagotchi;

import javagotchi.controller.Controller;
import javagotchi.controller.ControllerImpl;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.view.menu.Menu;
import javagotchi.view.menu.MenuManager;
import javagotchi.view.menu.MenuManagerImpl;
import javagotchi.view.menu.StartMenu;

public class Application {

        public static void main(String[] args) {
                Javagotchi model = new JavagotchiImpl();
                Controller controller = new ControllerImpl();
                MenuManager menuManager = new MenuManagerImpl(controller, model);
                Menu menu = new StartMenu(menuManager);
                menu.show();
                System.out.println("Starting Tamagotchi application..."); 
        }

}