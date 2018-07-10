package javagotchi.view.menu;
/*
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.controller.InfoManager;
import javagotchi.model.information.Information;

//DA SISTEMARE

public class InfoMenu implements Menu {
    private static final double MENU_PERC_WIDTH = 0.3;//0.22
    private static final double MENU_PERC_HEIGHT = 0.3;//0.22
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    private JLabel nameFieldLabel;
    private JLabel avatarFieldLabel;
    private JLabel genderFieldLabel;
    private JLabel nameFieldLabel1;
    private JLabel avatarFieldLabel1;
    private JLabel genderFieldLabel1;
    private InfoManager infoManager;
    private Controller controller;

    public InfoMenu (MenuManager menuManager, Controller controller) {
    	this.controller = controller;
    	infoManager = controller.getInfoManager();
    	nameFieldLabel = new JLabel("Name" + ":");
        avatarFieldLabel = new JLabel("Avatar" + ":");
        genderFieldLabel = new JLabel("Gender" + ": ");

        System.out.println("Creating StartMenu..."); // log for testing

        this.frame = Optional.of(new JFrame("Tamagotchi"));
        this.frame.get().setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        final JPanel infoPanel = new JPanel();	//pannello per le informazioni del avatar 
        final JPanel southPanel = new JPanel();	//pannello dei bottoni
        final JPanel mainPanel = new JPanel();	//pannello contenitore

        /////////////DA ELIMINARE
        final JPanel infoPanel1 = new JPanel();	//pannello per le informazioni del avatar 
        infoPanel.setLayout(new GridBagLayout());
        nameFieldLabel1 = new JLabel("Name" + ":");
        avatarFieldLabel1 = new JLabel("Avatar" + ":");
        genderFieldLabel1 = new JLabel("Gender" + ": ");
        /////////////////////////////////////////////////////////////////////////////////////////////////

        final JButton backButton = new JButton("BACK");
        final JButton exitButton = new JButton("EXIT");

        mainPanel.setLayout(new BorderLayout());
        infoPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(new TitledBorder("TAMAGOTCHI INFO")); 
        final GridBagConstraints constraints = new GridBagConstraints(); 

        constraints.gridy = 0; //row1
        constraints.insets = new Insets(3, 3, 3, 3);

        infoPanel.add(nameFieldLabel, constraints); 
        constraints.gridy++; //row2
        infoPanel.add(avatarFieldLabel, constraints);
        constraints.gridy++; //row3
        infoPanel.add(genderFieldLabel, constraints);
        
        ////////////////////////////////////////ELIMINARE
        infoPanel1.setLayout(new GridBagLayout());
        constraints.gridy=0;
        infoPanel1.add(nameFieldLabel1, constraints); 
        constraints.gridy++; //row2
        infoPanel1.add(avatarFieldLabel1, constraints);
        constraints.gridy++; //row3
        infoPanel1.add(genderFieldLabel1, constraints);
        //////////////////////////////////////////////

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Closing application...");
                System.exit(0);
            }
        });

        southPanel.add(backButton);
        southPanel.add(exitButton);

        mainPanel.add(infoPanel, BorderLayout.CENTER);//CENTER
        mainPanel.add(infoPanel1, BorderLayout.EAST);
        mainPanel.add(southPanel, BorderLayout.SOUTH);
        this.frame.get().setResizable(true);
        this.frame.get().getContentPane().add(mainPanel);
        this.frame.get().setLocationRelativeTo(null);
    }

    private void setField() throws FileNotFoundException, IOException {
    	List<Information> listInformation = new ArrayList<>();
    	if(( listInformation= this.controller.getInfoManager().getListInfo()) != null){
			nameFieldLabel.setText("Name" + ": " + listInformation.get(0).getName().toUpperCase());
			avatarFieldLabel.setText("Avatar" + ": " + listInformation.get(0).getAvatar().toString().toUpperCase());
			genderFieldLabel.setText("Gender" + ": " + listInformation.get(0).getGender().toString().toUpperCase());

			nameFieldLabel1.setText("Name" + ": " + listInformation.get(1).getName().toUpperCase());
			avatarFieldLabel1.setText("Avatar" + ": " + listInformation.get(1).getAvatar().toString().toUpperCase());
			genderFieldLabel1.setText("Gender" + ": " + listInformation.get(1).getGender().toString().toUpperCase());
    	} else {
    		System.out.println("No info too show");
    	}
    }

    @Override
    public void show() {
        if (this.frame.isPresent()) {
        	try {
				this.setField();
			} catch (IOException e) {
				e.printStackTrace();
			}
    		this.frame.get().setVisible(true);
            System.out.println("Showing Info...");
            return;
        }
    }
}
*/

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.controller.InfoManager;
import javagotchi.controller.InfoManagerImpl;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Information;

public class InfoMenu implements Menu {

    private static final double MENU_PERC_WIDTH = 0.35;
    private static final double MENU_PERC_HEIGHT = 0.5;
    private static final int TABLES_NUM = 1;

    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    private InfoManager infoManager;

    public InfoMenu(final Controller controller) {
    	JPanel mainPanel = new JPanel();
        this.infoManager = controller.getInfoManager();
        List<Information> infoList = new ArrayList<>();
        infoList = infoManager.getListInfo();
        System.out.println("Creating InfoMenu..."); 
        this.frame = Optional.of(new JFrame("Tamagotchi - Information"));
        this.frame.get().setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        List<InfoTableLine> lines = new ArrayList<>();
        
        infoList.forEach(e -> {
        	lines.add(new InfoTableLine(e.getName(), e.getAvatar().toString(), e.getGender().toString(), e.getAge()));
        });

        InfoTableModel tableModel = new InfoTableModel(lines, controller);
        JTable valuesTable = new JTable(tableModel);

        JScrollPane scrc1 = new JScrollPane(valuesTable);
        scrc1.setBorder(new TitledBorder("Tamagotchi - Information")); 
        mainPanel.add(scrc1);

        this.frame.get().getContentPane().add(mainPanel, BorderLayout.CENTER);
        this.frame.get().setResizable(true);
        this.frame.get().setLocationRelativeTo(null);
        this.frame.get().setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE);
    }

    @Override
    public void show() {
        if (this.frame.isPresent()) {
            this.frame.get().setVisible(true);
            System.out.println("Showing StatsMenu...");
        }
    }
}
