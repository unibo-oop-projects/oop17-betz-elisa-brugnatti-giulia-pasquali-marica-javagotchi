package javagotchi.view.menu;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;


public class MainMenu implements Menu {

    private static final double MENU_PERC_WIDTH = 0.30;
    private static final double MENU_PERC_HEIGHT = 0.30;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;

    public MainMenu(final Controller controller) {
        System.out.println("Creating MainMenu..."); // log for testing
        this.frame = Optional.of(new JFrame("Menu"));
        this.frame.get().setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel panel = new JPanel();
        final JButton selectionButton = new JButton("Select Avatar");
        final JButton infoButton = new JButton("Info");
        final JButton guideButton = new JButton("Guide");
        final JButton exitButton = new JButton("Exit");
        final JButton freePetButton = new JButton("Free Tamagotchi");
        /*
         * final JButton changeSettingsAvatarButton = new JButton("change Avatar Settings");
         * final JButton statisticsButton= new JButton("Statistics");
         */

       selectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
            	MainMenu.this.frame.get().setVisible(false);
            	System.out.println("Selcting avatar...");
                controller.getMenuManager().showSavedAvatarMenu();
            }
        });
       
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Exiting application...");
                System.exit(0);
            }
        });

        infoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
            	MainMenu.this.frame.get().setVisible(false);
                controller.getMenuManager().showInfoMenu();
            }
        });
        
        freePetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
            	MainMenu.this.frame.get().setVisible(false);
            	System.out.println("Free avatar...");
                controller.getMenuManager().showFreePetMenu();
            }
        });
        panel.setLayout(new GridBagLayout());
        panel.setBorder(new TitledBorder("Game Menu")); 
        final GridBagConstraints constraints = new GridBagConstraints(); 
        constraints.gridy = 0; // row 1
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.fill = GridBagConstraints.HORIZONTAL; 
        panel.add(selectionButton, constraints); 
        constraints.gridy++; // row 2
        panel.add(infoButton, constraints);
        constraints.gridy++; // row 3
        panel.add(guideButton, constraints);
        constraints.gridy++; // row 4
        panel.add(freePetButton, constraints);
        constraints.gridy++; // row 5
        panel.add(exitButton, constraints);

        this.frame.get().setResizable(false);
        this.frame.get().getContentPane().add(panel);
        this.frame.get().setLocationRelativeTo(null);
    }

    @Override
    public void show() {
        if (this.frame.isPresent()) {
            this.frame.get().setVisible(true);
            System.out.println("Showing MainMenu..."); // log
            return;
        }
    }
}
