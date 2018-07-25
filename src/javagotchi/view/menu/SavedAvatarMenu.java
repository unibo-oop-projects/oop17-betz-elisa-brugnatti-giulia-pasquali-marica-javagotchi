package javagotchi.view.menu;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Information;

public class SavedAvatarMenu<JRadioButtons> implements Menu {
    private static final double PERC_WIDTH = 0.6;
    private static final double PERC_HEIGHT = 0.49;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private JFrame frame;
    private Controller controller;
    private View view;
    private List<JRadioButton> buttons;
    private List<Javagotchi> listInformation;
    private Javagotchi avatarChosen;
    private List<JLabel> imagesLabel;
    private JPanel avatarPanel;
    private final GridBagConstraints constraint;
    private String avatarToDelete;
    
    public SavedAvatarMenu(final Controller controller, final View view) {
    	this.view = view;
        this.controller = controller;
        this.imagesLabel = view.getImagesList();
        System.out.println("Creating SavedAvatarMenu...");

        this.frame = new JFrame("Tamagotchi  -  Saved Avatar");
        this.frame.setSize((int) (screenSize.getWidth() * PERC_WIDTH), (int) (screenSize.getHeight() * PERC_HEIGHT));

        this.frame.setDefaultCloseOperation ( WindowConstants.EXIT_ON_CLOSE );
        final JPanel mainPanel = new JPanel();
        this.avatarPanel = new JPanel();		//cat, fox, panda
        final JButton playButton = new JButton("PLAY");
        final JButton backButton = new JButton("BACK");
        final JButton newAvatarButton = new JButton("NEW AVATAR");
        final JButton deleteButton = new JButton("FREE AVATAR");
        
        final ButtonGroup buttonsGroup= new ButtonGroup();
    	buttons = IntStream.range(0, 3).mapToObj(i -> new JRadioButton(" ")).peek(buttonsGroup ::add).peek(jb -> jb.setEnabled(false)).collect(Collectors.toList());
    	
        mainPanel.setBorder(new TitledBorder("Saved Avatar")); 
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

        this.avatarChosen = new JavagotchiImpl();
        mainPanel.add(avatarPanel, BorderLayout.CENTER);

        JPanel settingPanel = new JPanel();
        settingPanel.add(playButton);
        settingPanel.add(newAvatarButton);
        settingPanel.add(deleteButton);
        settingPanel.add(backButton);
        mainPanel.add(settingPanel, BorderLayout.SOUTH);
        
        playButton.addActionListener(e -> {
        	buttons.forEach(j ->{
        		if (j.isSelected()) {
            		int index = this.buttons.indexOf(j);
            		this.avatarChosen = this.listInformation.get(index);
               	}
        	});
        	SavedAvatarMenu.this.frame.setVisible(false); 
        	System.out.println("Avatar scelto:" + avatarChosen.getInformation().getName());
            //ELi da qui devi chiamare la tua roba AvatarChosen contiene una copia dell'avatar
        });

        backButton.addActionListener(e -> {
        	SavedAvatarMenu.this.frame.setVisible(false); 
            SavedAvatarMenu.this.view.
            getMenuManager().showMainMenu();
        });


        newAvatarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                SavedAvatarMenu.this.frame.setVisible(false);
                System.out.println("Selcting NEW avatar...");
                view.getMenuManager().showInitMenu();
            }
        });
        
        deleteButton.addActionListener(e -> {
        	int n = JOptionPane.showConfirmDialog(
                    frame, "Are you sure?",
                    "delete avatar question",
                    JOptionPane.YES_NO_OPTION);
            if (n == JOptionPane.YES_OPTION) {
            	buttons.forEach(j -> {
                    if (j.isSelected()) {
                        int index = this.buttons.indexOf(j);
                        avatarToDelete = this.listInformation.get(index).getInformation().getName();
                        SavedAvatarMenu.this.frame.setVisible(false); 
                        SavedAvatarMenu.this.view.getMenuManager().showMainMenu();
                     	controller.deleteAvatar(this.avatarToDelete);
                    }
            	});
            }/*
            buttons.forEach(j -> {
               if (j.isSelected()) {
                   int index = this.buttons.indexOf(j);
                   avatarToDelete = this.listInformation.get(index).getInformation().getName();
               }
            });*/
            
         }); 
        
        this.frame.setResizable(false);
        this.frame.getContentPane().add(mainPanel);
        this.frame.setLocationRelativeTo(null);
    }

    public void setAvatarPanel() {
    	listInformation = this.controller.getListJavagotchi();
    	constraint.gridy = 0;
    	constraint.gridx = 0;
    	listInformation.forEach(e -> {
    		buttons.get(listInformation.indexOf(e)).setEnabled(true);
			buttons.get(listInformation.indexOf(e)).setText(listInformation.get(listInformation.indexOf(e)).getInformation().getName().toUpperCase());
			if (listInformation.get(listInformation.indexOf(e)).getInformation().getAvatar().toString().equals(Avatar.FOX.toString())) {
    			avatarPanel.add( this.imagesLabel.get(0) , constraint);
    			this.imagesLabel.get(0).setEnabled(true);
    		} else if (listInformation.get(listInformation.indexOf(e)).getInformation().getAvatar().toString().equals(Avatar.PANDA.toString())) {
    			avatarPanel.add( this.imagesLabel.get(1) , constraint);
    			this.imagesLabel.get(1).setEnabled(true);
    		} else {
    			avatarPanel.add( this.imagesLabel.get(2) , constraint);
    			this.imagesLabel.get(2).setEnabled(true);
    		}
			constraint.gridx++;
    	});
    }
    
    @Override
    public void show() {
            this.setAvatarPanel();
            this.frame.setVisible(true);
            System.out.println("Showing SavedAvatar menu...");
    }
}