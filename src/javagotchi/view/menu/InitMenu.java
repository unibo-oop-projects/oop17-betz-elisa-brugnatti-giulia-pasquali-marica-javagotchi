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
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;


public class InitMenu implements Menu {
    private static final double NEWGAME_PERC_WIDTH = 0.3;
    private static final double NEWGAME_PERC_HEIGHT = 0.3;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> initFrame;
    private Gender selectedGender;
    private Avatar selectedAvatar;
    private String name;
    private Controller controller;
    private List<String> listAvatarUnavailable;
    private List<JRadioButton> buttons;
    private JTextField textField;
    private Boolean flag= false;
    public InitMenu(final MenuManager menuManager, final Controller controller) {
    	System.out.println("Creating Init menu...");
    	this.controller = controller;
        this.initFrame = Optional.of(new JFrame("Tamagotchi  -  InitSetting"));
        this.initFrame.get().setSize((int) (screenSize.getWidth() * NEWGAME_PERC_WIDTH), (int) (screenSize.getHeight() * NEWGAME_PERC_HEIGHT));
        this.initFrame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel mainPanel = new JPanel();
        final JPanel genderPanel = new JPanel();	//female, male
        final JPanel avatarPanel = new JPanel();	//wolf, fox, panda
        final JPanel namePanel = new JPanel();
        final List<String> avatarNameList = new ArrayList<>();
        avatarNameList.add(Avatar.FOX.toString());
        avatarNameList.add(Avatar.PANDA.toString());
        avatarNameList.add(Avatar.WOLF.toString());

        textField = new JTextField(40);
        listAvatarUnavailable = new ArrayList<>();
        listAvatarUnavailable = this.controller.getInfoManager().getListUnavatarAvailable();
        namePanel.add(textField);

        final ButtonGroup genderButtonGroup = new ButtonGroup();
        final ButtonGroup avatarButtonGroup = new ButtonGroup();
        buttons = IntStream.range(0, 3).mapToObj(i -> new JRadioButton()).peek(jb -> jb.setEnabled(true)).peek(avatarPanel::add).peek(avatarButtonGroup::add).collect(Collectors.toList());
        buttons.forEach(jb -> {
        	jb.setText(avatarNameList.get(buttons.indexOf(jb)));
        	this.listAvatarUnavailable.forEach(e -> {
        		if (e.equals(jb.getText())) {
        			jb.setEnabled(false);
        			//System.out.println("button name " + jb.getText() + " list " + e);
        		}
        	});

        	if (jb.isEnabled() && !flag) {
    			flag=true;
    			jb.doClick();
    			if (jb.getText().equals(Avatar.PANDA.toString())) {
    				this.selectedAvatar = Avatar.PANDA;
        		} else if(jb.getText().equals(Avatar.WOLF.toString())) {
        			this.selectedAvatar = Avatar.WOLF;
        		} else {
        			this.selectedAvatar = Avatar.FOX;
        		}
    		}
        });

        final JButton saveButton = new JButton("SAVE");
        final JButton exitButton = new JButton("EXIT");

        final JRadioButton maleButton = new JRadioButton("Male");
        maleButton.setName(Gender.MALE.toString());
        final JRadioButton femaleButton = new JRadioButton("Female");
        femaleButton.setName(Gender.FEMALE.toString());

        genderButtonGroup.add(maleButton);
        genderButtonGroup.add(femaleButton);

        mainPanel.setBorder(new TitledBorder("Avatar Settings")); 
        mainPanel.setLayout(new BorderLayout());

        genderPanel.setBorder(new TitledBorder("Gender"));
        genderPanel.setLayout(new GridBagLayout());
        avatarPanel.setBorder(new TitledBorder("Avatar"));
        avatarPanel.setLayout(new GridBagLayout());
        namePanel.setBorder(new TitledBorder("Name"));
        namePanel.setLayout(new GridBagLayout());

        final GridBagConstraints constraint = new GridBagConstraints(); 
        constraint.gridy = 0;	// row1
        constraint.gridx = 0;	// column1
        constraint.insets = new Insets(3, 3, 3, 3);

        constraint.fill = GridBagConstraints.HORIZONTAL; 
        genderPanel.add(maleButton, constraint); 
        namePanel.add(textField);

        constraint.gridy++; // row 2
        genderPanel.add(femaleButton, constraint);

        mainPanel.add(genderPanel, BorderLayout.WEST);
        mainPanel.add(avatarPanel, BorderLayout.CENTER);
        mainPanel.add(namePanel, BorderLayout.NORTH);

        JPanel settingPanel = new JPanel();
        settingPanel.add(saveButton);
        settingPanel.add(exitButton);
        mainPanel.add(settingPanel, BorderLayout.SOUTH);

        maleButton.doClick();

        this.selectedGender = Gender.MALE;

        //LISTENERS
        	//gender
        maleButton.addActionListener(e -> InitMenu.this.selectedGender = Gender.MALE);
        femaleButton.addActionListener(e -> InitMenu.this.selectedGender = Gender.FEMALE);

        	//avatar
        ActionListener ac = e -> {
        	final JRadioButton j=(JRadioButton) e.getSource();
        	if(j.isSelected()){
        		if(j.getText().equals(Avatar.PANDA.toString())) {
		        	InitMenu.this.selectedAvatar = Avatar.PANDA;
        		}else if(j.getText().equals(Avatar.WOLF.toString())) {
		        		InitMenu.this.selectedAvatar = Avatar.WOLF;
        		}else {
		        		InitMenu.this.selectedAvatar = Avatar.FOX;
        		}
        	}
        };

        buttons.forEach(jb -> jb.addActionListener(ac));

        	//control button
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Exiting application...");
                System.exit(0);
            }
        });

        saveButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e){
               name = textField.getText();
               InitMenu.this.initFrame.get().setVisible(false);
               System.out.println("STO PASSANDO: " + InitMenu.this.selectedAvatar);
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
