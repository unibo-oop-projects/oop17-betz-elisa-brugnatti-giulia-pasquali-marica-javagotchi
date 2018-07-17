package javagotchi.view.menu;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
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
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.controller.InfoManager;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;

public class FreePetMenu implements Menu {
    private static final double PERC_WIDTH = 0.32;
    private static final double PERC_HEIGHT =0.30;

    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    private Controller controller;

    private List<JRadioButton> buttons;
    private List<Javagotchi> listInformation;
    private List<String> listAvatarToDelete;
    
    public FreePetMenu(Controller controller) {
		listAvatarToDelete= new ArrayList<>();
		final JPanel avatarPanel = new JPanel();	//wolf, fox, panda
    	buttons = IntStream.range(0, 3).mapToObj(i -> new JRadioButton(" ")).peek(jb -> jb.setEnabled(false)).peek(jb -> avatarPanel.add(jb)).collect(Collectors.toList());
        this.controller = controller;
        System.out.println("Creating FreeAvatarMenu...");
        this.frame = Optional.of(new JFrame("Tamagotchi  -  Free Avatar"));
        this.frame.get().setSize((int) (screenSize.getWidth() * PERC_WIDTH),(int) (screenSize.getHeight() * PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        final JPanel mainPanel = new JPanel();

        final JButton okButton = new JButton("OK");
        final JButton backButton = new JButton("BACK");

        mainPanel.setBorder(new TitledBorder("Free Avatar")); 
        mainPanel.setLayout(new BorderLayout());

        avatarPanel.setBorder(new TitledBorder("Avatar"));
        avatarPanel.setLayout(new GridBagLayout());

        mainPanel.add(avatarPanel, BorderLayout.CENTER);

        JPanel settingPanel = new JPanel();
        settingPanel.add(okButton);
        settingPanel.add(backButton);

        mainPanel.add(settingPanel, BorderLayout.SOUTH);

        okButton.addActionListener(e -> {
        	buttons.forEach(j ->{
        		if (j.isSelected()) {
            		this.listAvatarToDelete.add(j.getText().toLowerCase());
            	}
        	});

        	controller.getInfoManager().deleteAvatar(this.listAvatarToDelete);
        	FreePetMenu.this.frame.get().setVisible(false); 
            FreePetMenu.this.controller.getMenuManager().showMainMenu();
        }); 

        backButton.addActionListener(e -> {
        	FreePetMenu.this.frame.get().setVisible(false); 
            FreePetMenu.this.controller.getMenuManager().showMainMenu();
        });

        this.frame.get().setResizable(false);
        this.frame.get().getContentPane().add(mainPanel);
        this.frame.get().setLocationRelativeTo(null);
    }

	private void getInfoFile() {
    	listInformation = new ArrayList<>();
    	listInformation = this.controller.getInfoManager().getListJavagotchi();
    	listInformation.forEach (e-> {
    		buttons.get(listInformation.indexOf(e)).setEnabled(true);
			buttons.get(listInformation.indexOf(e)).setText(listInformation.get(listInformation.indexOf(e)).getInfo().getName().toUpperCase());
			System.out.println("\t\tindice" + listInformation.indexOf(e) + 
								"\n\t\tlista: " + listInformation.get(listInformation.indexOf(e)).getInfo().getName().toUpperCase());
    	});
    }

	@Override
    public void show() {
        if (this.frame.isPresent()) {
        	this.getInfoFile();
            this.frame.get().setVisible(true);
            System.out.println("Showing StatsMenu...");
        }
    }
}
