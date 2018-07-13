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
        
        final JButton startButton = new JButton("START");
        final JButton exitButton = new JButton("EXIT");

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                StartMenu.this.frame.get().setVisible(false);
                controller.getMenuManager().showInitMenu();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Closing application...");
                System.exit(0);
            }
        });

        panel.setLayout(new GridBagLayout());
        panel.setBorder(new TitledBorder("TAMAGOTCHI STARTING MENU")); 
        final GridBagConstraints constraints = new GridBagConstraints(); 
        constraints.gridy = 0; // riga 
        //cnst.gridx = 4;
        //cnst.weightx=1;
        //cnst.weighty=1; 
        constraints.ipadx = 50;	//dimensione del bottone (asse x)
        //cnst.ipady = 50;		//dimensione del bottone (asse y)
        constraints.insets = new Insets(3, 3, 3, 3);
        //cnst.anchor = GridBagConstraints.CENTER;
        //cnst.fill = GridBagConstraints.NONE; 

        panel.add(startButton, constraints); 
        constraints.gridy++; // riga 2
        /*cnst.insets.top = 0;
        cnst.insets.bottom = 0;
        cnst.insets.left = 0;
        cnst.insets.right = 0;*/
        constraints.ipadx = 60;
        constraints.ipady = 0;
        // cnst.gridx = 0;
        //cnst.anchor = GridBagConstraints.LAST_LINE_END;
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
