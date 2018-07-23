package javagotchi.view.menu;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import javagotchi.controller.Controller;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.view.View;


public class ViewImpl implements View {
     private final Controller controller;
     private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
     private static final double WIDTH_PERC = 0.5;
     private static final double HEIGHT_PERC = 0.8;
     private MenuManager menu;
     private Javagotchi model = new JavagotchiImpl();

     public ViewImpl(final Controller controller) {
            this.controller = controller;
            this.setMenu((new MenuManagerImpl(controller, model)));
     }

    @Override
    public MenuManager getMenu() {
        return this.menu;
    }

    @Override
    public void setMenu(final MenuManager menu) {
        this.menu = menu;
    }
}
