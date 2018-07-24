package javagotchi;

import javagotchi.controller.Controller;
import javagotchi.controller.ControllerImpl;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.view.menu.Menu;
import javagotchi.view.menu.MenuManager;
import javagotchi.view.menu.MenuManagerImpl;
import javagotchi.view.menu.StartMenu;
import javagotchi.view.menu.View;
import javagotchi.view.menu.ViewImpl;

public class Application {

    public static void main(final String[] args) {
        Controller controller = ControllerImpl.getControllerImpl();
        View view = new ViewImpl(controller);
        controller.registerView(view);
        view.getMenuManager().showStartMenu();
        System.out.println("Starting Tamagotchi application..."); 
    }
}
