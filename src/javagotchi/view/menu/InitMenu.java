package javagotchi.view.menu;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Optional;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.controller.InfoManager;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;



public class InitMenu implements Menu {

    private static final double NEWGAME_PERC_WIDTH = 0.3;
    private static final double NEWGAME_PERC_HEIGHT = 0.3;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> initFrame;
    //private Controller controller;
    private Gender selectedGender;
    private Avatar selectedAvatar;
    private String name;
    private Controller controller;
    //private InfoManager infoManager;

    public InitMenu(final MenuManager menuManager, final Controller controller) {
    	//infoManager= controller.getInfoManager();
        this.controller = controller;
        System.out.println("Creating Init menu...");
        this.initFrame = Optional.of(new JFrame("Tamagotchi  -  InitSetting"));
        this.initFrame.get().setSize((int) (screenSize.getWidth() * NEWGAME_PERC_WIDTH),(int) (screenSize.getHeight() * NEWGAME_PERC_HEIGHT));
        this.initFrame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel mainPanel = new JPanel();
        final JPanel genderPanel = new JPanel();	//female, male
        final JPanel avatarPanel = new JPanel();	//wolf, fox, panda
        final JPanel namePanel = new JPanel();
        final JTextField textField = new JTextField(40);

        namePanel.add(textField);
        
        final JButton saveButton = new JButton("SAVE");
        //final JButton backButton = new JButton("BACK");
        final JButton exitButton = new JButton("EXIT");

        final JRadioButton maleButton = new JRadioButton("Male");
        maleButton.setName(Gender.MALE.toString());       
        final JRadioButton femaleButton = new JRadioButton("Female");
        femaleButton.setName(Gender.FEMALE.toString());
        
        final JRadioButton pandaButton = new JRadioButton("Panda");
        pandaButton.setName(Avatar.PANDA.toString());

        final JRadioButton foxButton = new JRadioButton("Fox");
        foxButton.setName(Avatar.FOX.toString());
        
        final JRadioButton wolfButton = new JRadioButton("Wolf");
        wolfButton.setName(Avatar.WOLF.toString());
// inserisci spazio nome

        final ButtonGroup genderButtonGroup = new ButtonGroup();
        final ButtonGroup avatarButtonGroup = new ButtonGroup();
        
        genderButtonGroup.add(maleButton);
        genderButtonGroup.add(femaleButton);

        avatarButtonGroup.add(pandaButton);
        avatarButtonGroup.add(foxButton);
        avatarButtonGroup.add(wolfButton);

        mainPanel.setBorder(new TitledBorder("Avatar Settings")); 
        mainPanel.setLayout(new BorderLayout());

        genderPanel.setBorder(new TitledBorder("Gender"));
        genderPanel.setLayout(new GridBagLayout());
        avatarPanel.setBorder(new TitledBorder("Avatar"));
        avatarPanel.setLayout(new GridBagLayout());
        namePanel.setBorder(new TitledBorder("Name"));
        namePanel.setLayout(new GridBagLayout());
        
        final GridBagConstraints constraint = new GridBagConstraints(); 
        constraint.gridy = 0; // row1
        constraint.gridx= 0;	// column1
        
        constraint.insets = new Insets(3, 3, 3, 3);
        
        constraint.fill = GridBagConstraints.HORIZONTAL; 
        genderPanel.add(maleButton, constraint); 
        avatarPanel.add(pandaButton, constraint);
        namePanel.add(textField);

        constraint.gridy++; // row 2
        genderPanel.add(femaleButton, constraint);
        constraint.gridx++;
        constraint.gridy--;
        avatarPanel.add(foxButton, constraint);

        constraint.gridx++; // row 3
        avatarPanel.add(wolfButton, constraint);

        mainPanel.add(genderPanel, BorderLayout.WEST);
        mainPanel.add(avatarPanel, BorderLayout.CENTER);
        mainPanel.add(namePanel, BorderLayout.NORTH);
       
        JPanel settingPanel = new JPanel();
        settingPanel.add(saveButton);
        //settingPanel.add(backButton);
        settingPanel.add(exitButton);
        mainPanel.add(settingPanel, BorderLayout.SOUTH);

        maleButton.doClick();
        pandaButton.doClick();
        
        //CARATTERISTICHE DI DEFAULT
        this.selectedGender = Gender.MALE;
        this.selectedAvatar = Avatar.PANDA;
        
        
        //LISTENERS
        
        //gender
        maleButton.addActionListener(e -> InitMenu.this.selectedGender = Gender.MALE);
        femaleButton.addActionListener(e -> InitMenu.this.selectedGender = Gender.FEMALE);
        
        //avatar
        pandaButton.addActionListener(e -> InitMenu.this.selectedAvatar = Avatar.PANDA);
        foxButton.addActionListener(e -> InitMenu.this.selectedAvatar = Avatar.FOX);
        wolfButton.addActionListener(e -> InitMenu.this.selectedAvatar = Avatar.WOLF);
        
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Exiting application...");
                System.exit(0);
            }
        });
        
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {     
               name = textField.getText();
               System.out.println("NAME:"+ name + "\nGENDER: " + InitMenu.this.selectedGender +"\nAVATAR: " + InitMenu.this.selectedAvatar  );
               InitMenu.this.initFrame.get().setVisible(false);
               InitMenu.this.controller.setUserAvatarChoices(InitMenu.this.name, InitMenu.this.selectedAvatar, InitMenu.this.selectedGender);
               menuManager.showMainMenu();
            }
         });
        
        this.initFrame.get().getContentPane().add(mainPanel);
        this.initFrame.get().setLocationRelativeTo(null);
    }

    @Override
    public void show() {
        if (this.initFrame.isPresent()) {
            this.initFrame.get().setVisible(true);
            System.out.println("Showing New Game menu...");
            return;
        }
    }
}
