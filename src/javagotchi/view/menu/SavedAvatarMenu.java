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

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Information;

public class SavedAvatarMenu implements Menu {
    private static final double PERC_WIDTH = 0.3;
    private static final double PERC_HEIGHT = 0.3;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    private Controller controller;
    private View view;
    private List<JRadioButton> buttons;
    private List<Javagotchi> listInformation;
    private Javagotchi avatarChosen;

    public SavedAvatarMenu(final Controller controller, final View view) {

    	buttons = IntStream.range(0, 3).mapToObj(i -> new JRadioButton(" ")).peek(jb -> jb.setEnabled(false)).collect(Collectors.toList());
    	this.view= view;
        this.controller = controller;
        System.out.println("Creating SavedAvatarMenu...");

        this.frame = Optional.of(new JFrame("Tamagotchi  -  Saved Avatar"));
        this.frame.get().setSize((int) (screenSize.getWidth() * PERC_WIDTH), (int) (screenSize.getHeight() * PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        final JPanel mainPanel = new JPanel();
        final JPanel avatarPanel = new JPanel();	//cat, fox, panda

        final JButton playButton = new JButton("PLAY");
        final JButton backButton = new JButton("BACK");
        final JButton newAvatarButton = new JButton("NEW AVATAR");

        mainPanel.setBorder(new TitledBorder("Saved Avatar")); 
        mainPanel.setLayout(new BorderLayout());

        avatarPanel.setBorder(new TitledBorder("Avatar"));
        avatarPanel.setLayout(new GridBagLayout());

        buttons.forEach(e -> avatarPanel.add(e));
        
        this.avatarChosen = new JavagotchiImpl();
        mainPanel.add(avatarPanel, BorderLayout.CENTER);

        JPanel settingPanel = new JPanel();
        settingPanel.add(playButton);
        settingPanel.add(newAvatarButton);
        settingPanel.add(backButton);

        mainPanel.add(settingPanel, BorderLayout.SOUTH);

        buttons.forEach(e -> e.addActionListener(l -> {
            //dovrai passare qualche info ad Eli
        }));
        
        playButton.addActionListener(e -> {
        	buttons.forEach(j ->{
        		if (j.isSelected()) {
            		int index= this.buttons.indexOf(j);
            		this.avatarChosen =this.listInformation.get(index);
               	}
        	});
        	SavedAvatarMenu.this.frame.get().setVisible(false); 
        	System.out.println("Avatar scelto:" + avatarChosen.getInformation().getName());
            //ELi da qui devi chiamare la tua roba AvatarChosen contiene una copia dell'avatar
        });
        
        backButton.addActionListener(e -> {
        	SavedAvatarMenu.this.frame.get().setVisible(false); 
            SavedAvatarMenu.this.view.
            getMenuManager().showMainMenu();
        });


        newAvatarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                SavedAvatarMenu.this.frame.get().setVisible(false);
                System.out.println("Selcting NEW avatar...");
                view.getMenuManager().showInitMenu();
            }
        });

        this.frame.get().setResizable(false);
        this.frame.get().getContentPane().add(mainPanel);
        this.frame.get().setLocationRelativeTo(null);
    }

    @Override
    public void show() {
        if (this.frame.isPresent()) {
            this.getInfoFile();
            this.frame.get().setVisible(true);
            System.out.println("Showing SavedAvatar menu...");
            return;
        }
    }

    private void getInfoFile() {
    	listInformation = new ArrayList<>();
    	listInformation = this.controller.getListJavagotchi();
    	listInformation.forEach(e -> {
    		buttons.get(listInformation.indexOf(e)).setEnabled(true);
			buttons.get(listInformation.indexOf(e)).setText(listInformation.get(listInformation.indexOf(e)).getInformation().getName().toUpperCase());
    	});
    }
}
