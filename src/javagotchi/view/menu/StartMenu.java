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


public class StartMenu implements Menu{
    private static final double MENU_PERC_WIDTH = 0.30;
    private static final double MENU_PERC_HEIGHT = 0.30;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    
public StartMenu(Controller controller) {
        System.out.println("Creating StartMenu..."); 
        this.frame = Optional.of(new JFrame("Tamagotchi"));
        this.frame.get().setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel panel = new JPanel();

        final JButton startButton = new JButton("NEW GAME ");
        final JButton exitButton = new JButton("EXIT");
        final JButton resume = new JButton("RESUME");

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                StartMenu.this.frame.get().setVisible(false);
                controller.getMenuManager().showInitMenu();
                controller.getInfoManager().writeNewInfoFile();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Closing application...");
                System.exit(0);
            }
        });

        resume.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("riprendi partita...");
                StartMenu.this.frame.get().setVisible(false);
                controller.getInfoManager().resumeFile();
                controller.getMenuManager().showSavedAvatarMenu();
            }
        });

        panel.setLayout(new GridBagLayout());
        panel.setBorder(new TitledBorder("TAMAGOTCHI STARTING MENU")); 
        final GridBagConstraints constraints = new GridBagConstraints(); 
        constraints.gridy = 0; // riga 
        //constraints.ipadx = 20;	//dimensione del bottone (asse x)
        constraints.insets = new Insets(3, 3, 3, 3);
        panel.add(startButton, constraints); 

        constraints.gridy++; // riga 2
        constraints.ipadx = 10;
        constraints.ipady = 0;
        constraints.fill = GridBagConstraints.NONE;
        panel.add(resume, constraints);
        
        constraints.gridy++; // riga 3
        constraints.ipadx = 40;
        constraints.ipady = 0;
        constraints.fill = GridBagConstraints.NONE;
        panel.add(exitButton, constraints);

        this.frame.get().setResizable(false);
        this.frame.get().getContentPane().add(panel);
        this.frame.get().setLocationRelativeTo(null);
    }

    @Override
    public void show() {
        if (this.frame.isPresent()) {
            this.frame.get().setVisible(true);
            System.out.println("Showing StartMenu...");
            return;
        }
    }
}
