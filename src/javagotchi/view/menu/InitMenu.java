package javagotchi.view.menu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

import javagotchi.controller.Controller;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Gender;

public class InitMenu implements Menu {
    private static final double NEWGAME_PERC_WIDTH = 0.6;
    private static final double NEWGAME_PERC_HEIGHT = 0.58;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private final View view;
    private final Controller controller;
    private JFrame frame;
    private Gender selectedGender;
    private Avatar selectedAvatar;
    private String name;
    private List<String> listAvatarUnavailable;
    private List<Javagotchi> listInformation;
    private final List<JRadioButton> buttons;
    private final JTextField textField;
    private Boolean flag = false;
    List<JLabel>imagesLabel;
    
    public InitMenu(final Controller controller, final View view) {
        System.out.println("Creating Init menu...");
        this.controller = controller;
        this.view= view;
        this.listAvatarUnavailable = this.controller.getListUnavatarAvailable();
        this.listInformation = this.controller.getListJavagotchi();
        
        List<String> avatarNameList = view.getListAvatarName();
        imagesLabel = view.getImagesList();
                
        textField = new JTextField(30);
        textField.setDocument(new JTextFieldLimit(10));
        this.frame = new JFrame("Tamagotchi  -  InitSetting");
        this.frame.setSize((int) (screenSize.getWidth() * NEWGAME_PERC_WIDTH), (int) (screenSize.getHeight() * NEWGAME_PERC_HEIGHT));
        this.frame.setDefaultCloseOperation ( WindowConstants.DO_NOTHING_ON_CLOSE );
        frame.addWindowListener ( new WindowAdapter (){
        	public void windowClosing ( WindowEvent e) {
	        	int n = JOptionPane . showConfirmDialog (frame ,"Do you really want to quit without saving ?",
	        	" Quitting ..", JOptionPane . YES_NO_OPTION );
	        	if (n == JOptionPane . YES_OPTION ){
	        		System . exit (0) ;
	        	}
        	}
        });
        final JPanel mainPanel = new JPanel();
        final JPanel genderPanel = new JPanel();	//female, male's buttons panel
        final JPanel avatarPanel = new JPanel();	//cat, fox, panda's buttons panel
        final JPanel namePanel = new JPanel();		// avatar's name panel

        final ButtonGroup genderButtonGroup = new ButtonGroup();
        final ButtonGroup avatarButtonGroup = new ButtonGroup();

        namePanel.add(textField);
        
        buttons = IntStream.range(0, 3).mapToObj(i -> new JRadioButton()).peek(jb -> jb.setEnabled(true)).peek(avatarButtonGroup::add).collect(Collectors.toList());
        buttons.forEach(jb -> {
            jb.setText(avatarNameList.get(buttons.indexOf(jb)));
            this.listAvatarUnavailable.forEach(e -> {
                if (e.equals(jb.getText())) {
                    jb.setEnabled(false);
                    imagesLabel.get(buttons.indexOf(jb)).setEnabled(false);;
                }
            });

        	if (jb.isEnabled() && !flag) {
    			flag = true;				
    			jb.doClick();
    			if (jb.getText().equals(Avatar.PANDA.toString())) {
    				this.selectedAvatar = Avatar.PANDA;
        		} else if (jb.getText().equals(Avatar.CAT.toString())) {
        			this.selectedAvatar = Avatar.CAT;
        		} else {
        			this.selectedAvatar = Avatar.FOX;
        		}
    		}
        });

        final JButton saveButton = new JButton("SAVE");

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
        constraint.gridy = 0;    // row1
        constraint.gridx = 0;    // column1
        constraint.insets = new Insets(3, 3, 3, 3);

        constraint.fill = GridBagConstraints.HORIZONTAL; 
        genderPanel.add(maleButton, constraint); 
        namePanel.add(textField);
        imagesLabel.forEach(e->{
    		avatarPanel.add(e, constraint);
    		constraint.gridx++;
    	});
        
        constraint.gridx=0;	// column1 in order to alli
        constraint.gridy++; // row 2
        genderPanel.add(femaleButton, constraint);
        buttons.forEach(e->{
        	avatarPanel.add(e, constraint);
        	constraint.gridx++;
        });

        mainPanel.add(genderPanel, BorderLayout.WEST);
        mainPanel.add(avatarPanel, BorderLayout.CENTER);
        mainPanel.add(namePanel, BorderLayout.NORTH);

        JPanel settingPanel = new JPanel();
        settingPanel.add(saveButton);
        mainPanel.add(settingPanel, BorderLayout.SOUTH);

        maleButton.doClick();

        this.selectedGender = Gender.MALE;

        //LISTENERS
            //gender
        maleButton.addActionListener(e -> InitMenu.this.selectedGender = Gender.MALE);
        femaleButton.addActionListener(e -> InitMenu.this.selectedGender = Gender.FEMALE);

        	//avatar
        ActionListener ac = e -> {
            final JRadioButton j = (JRadioButton) e.getSource();
            if (j.isSelected()) {
                if (j.getText().equals(Avatar.PANDA.toString())) {
                    InitMenu.this.selectedAvatar = Avatar.PANDA;
                } else if (j.getText().equals(Avatar.CAT.toString())) {
                        InitMenu.this.selectedAvatar = Avatar.CAT;
                } else {
                        InitMenu.this.selectedAvatar = Avatar.FOX;
                }
            }
        };

        buttons.forEach(jb -> jb.addActionListener(ac));

         //save button
        saveButton.addActionListener(new ActionListener(){
        	public void actionPerformed(final ActionEvent e) {
        		if(checkName(textField.getText())) {
        			name = textField.getText();
        			InitMenu.this.frame.setVisible(false);
        			InitMenu.this.controller.setUserAvatarChoices(InitMenu.this.name, InitMenu.this.selectedAvatar, InitMenu.this.selectedGender);
        			view.getMenuManager().showMainMenu();
        		}else{
        			JOptionPane.showMessageDialog (frame , "Write a name please ..");
        		}
            }
         });
        this.frame.setResizable(false);
        this.frame.getContentPane().add(mainPanel);
        this.frame.setLocationRelativeTo(null);
    }
    
    @Override
    public void show() {
        this.frame.setVisible(true);
        System.out.println("Showing New Game menu...");
        return;
    }

    final boolean checkName(String name) {			//controlla se il textField del nome del avatar
    	String firstName= "";
    	firstName=name;
        return firstName.equals("") ? false : true;
    }
    
    class JTextFieldLimit extends PlainDocument {		//limita il numero di carattere che è possibile inserire nel textField del nome dell'avatar
		private static final long serialVersionUID = 1L;
		private int limit;
    	  JTextFieldLimit(int limit) {
    	    super();
    	    this.limit = limit;
    	  }

    	  JTextFieldLimit(int limit, boolean upper) {
    	    super();
    	    this.limit = limit;
    	  }

    	  public void insertString(int offset, String str, AttributeSet attr) throws BadLocationException {
    		   if ((getLength() + str.length()) <= limit) {
    	    	      super.insertString(offset, str, attr);
    	    	    }
    	  }
    }
}