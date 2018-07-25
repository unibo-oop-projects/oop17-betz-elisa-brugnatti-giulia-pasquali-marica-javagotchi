package javagotchi.view.menu;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.controller.InfoManager;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;

public class FreePetMenu implements Menu {
    private static final double PERC_WIDTH = 0.6;
    private static final double PERC_HEIGHT = 0.49;

    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    private Controller controller;
    final View view;
    private List<JRadioButton> buttons;
    private List<Javagotchi> listInformation;
    private String avatarToDelete;
    private List<JLabel> imagesLabel;
    private JPanel avatarPanel;
    private final GridBagConstraints constraint;
    
    public FreePetMenu(Controller controller,  View view) {
    	this.view = view;
    	this.controller = controller;
    	avatarPanel = new JPanel();
        final JPanel mainPanel = new JPanel();
    	buttons = IntStream.range(0, 3).mapToObj(i -> new JRadioButton(" ")).peek(jb -> jb.setEnabled(false)).collect(Collectors.toList());
        imagesLabel = view.getImagesList();
        
        System.out.println("Creating FreeAvatarMenu...");
        this.frame = Optional.of(new JFrame("Tamagotchi  -  Free Avatar"));
        this.frame.get().setSize((int) (screenSize.getWidth() * PERC_WIDTH), (int) (screenSize.getHeight() * PERC_HEIGHT)); 
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        final JButton okButton = new JButton("OK");
        final JButton backButton = new JButton("BACK");

        mainPanel.setBorder(new TitledBorder("Free Avatar")); 
        mainPanel.setLayout(new BorderLayout());

        avatarPanel.setBorder(new TitledBorder("Avatar"));
        avatarPanel.setLayout(new GridBagLayout());

        this.constraint = new GridBagConstraints(); 
        constraint.gridy = 1;    // row1
        constraint.gridx = 0;    // column1
        constraint.insets = new Insets(3, 3, 3, 3);

        constraint.fill = GridBagConstraints.HORIZONTAL; 

        buttons.forEach(e -> {
        	avatarPanel.add(e, constraint);
        	constraint.gridx++;
        });

        mainPanel.add(avatarPanel, BorderLayout.CENTER);

        JPanel settingPanel = new JPanel();
        settingPanel.add(okButton);
        settingPanel.add(backButton);

        mainPanel.add(settingPanel, BorderLayout.SOUTH);

        okButton.addActionListener(e -> {
           buttons.forEach(j -> {
              if (j.isSelected()) {
                  int index = this.buttons.indexOf(j);
                  avatarToDelete = this.listInformation.get(index).getInformation().getName();
              }
           });
           FreePetMenu.this.frame.get().setVisible(false); 
            FreePetMenu.this.view.getMenuManager().showMainMenu();
        	controller.deleteAvatar(this.avatarToDelete);
        }); 

        backButton.addActionListener(e -> {
           FreePetMenu.this.frame.get().setVisible(false); 
            FreePetMenu.this.view.getMenuManager().showMainMenu();
        });

        this.frame.get().setResizable(false);
        this.frame.get().getContentPane().add(mainPanel);
        this.frame.get().setLocationRelativeTo(null);
    }

    //richiedo al gestore al controller quali Tamagotchi sno ancora disponibili
    private void getInfoFile() {
    	listInformation = new ArrayList<>();
    	listInformation = this.controller.getListJavagotchi();
    	constraint.gridy = 0;
    	constraint.gridx = 0;
    	listInformation.forEach(e -> {
    		buttons.get(listInformation.indexOf(e)).setEnabled(true);
    		avatarPanel.add(imagesLabel.get(listInformation.indexOf(e)), constraint);
    		constraint.gridx++;
			buttons.get(listInformation.indexOf(e)).
					setText(listInformation.get(listInformation.indexOf(e)).
					getInformation().getName().toUpperCase());
    	});
    }

   @Override
    public void show() {
        if (this.frame.isPresent()) {
           this.getInfoFile();
            this.frame.get().setVisible(true);
            System.out.println("Showing InfoMenu...");
        }
    }
}