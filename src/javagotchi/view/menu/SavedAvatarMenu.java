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
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Information;

public class SavedAvatarMenu implements Menu {
	private static final double NEWGAME_PERC_WIDTH = 0.3;
    private static final double NEWGAME_PERC_HEIGHT = 0.3;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> initFrame;
    private Controller controller;
    private List<JButton> buttons;
    private List<Javagotchi> listInformation;
    public SavedAvatarMenu(final MenuManager menuManager, final Controller controller) {
    	//infoManager= controller.getInfoManager();
    	buttons = IntStream.range(0, 3).mapToObj(i -> new JButton(" ")).peek(jb -> jb.setEnabled(false)).collect(Collectors.toList());
        this.controller = controller;
        System.out.println("Creating SavedAvatarMenu...");
        this.initFrame = Optional.of(new JFrame("Tamagotchi  -  Saved Avatar"));
        this.initFrame.get().setSize((int) (screenSize.getWidth() * NEWGAME_PERC_WIDTH),(int) (screenSize.getHeight() * NEWGAME_PERC_HEIGHT));
        this.initFrame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        final JPanel mainPanel = new JPanel();
        final JPanel avatarPanel = new JPanel();	//wolf, fox, panda

        final JButton playButton = new JButton("PLAY");
        final JButton backButton = new JButton("BACK");
        final JButton exitButton = new JButton("EXIT");
        final JButton newAvatarButton = new JButton("NEW AVATAR");

        mainPanel.setBorder(new TitledBorder("Saved Avatar")); 
        mainPanel.setLayout(new BorderLayout());

        avatarPanel.setBorder(new TitledBorder("Avatar"));
        avatarPanel.setLayout(new GridBagLayout());

        buttons.forEach(e -> avatarPanel.add(e));

        mainPanel.add(avatarPanel, BorderLayout.CENTER);

        JPanel settingPanel = new JPanel();
        settingPanel.add(playButton);
        settingPanel.add(newAvatarButton);
        settingPanel.add(backButton);
        settingPanel.add(exitButton);

        mainPanel.add(settingPanel, BorderLayout.SOUTH);

        buttons.forEach(e-> e.addActionListener( l->{
        	//dovrai passare qualche info ad Eli
        }));

        backButton.addActionListener(e -> {
        	SavedAvatarMenu.this.initFrame.get().setVisible(false); 
            //SavedAvatarMenu.this.controller.getMenuManager().showMenu();
        });

        exitButton.addActionListener(new ActionListener() {
        	@Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Exiting application...");
                System.exit(0);
            }
        });

        newAvatarButton.addActionListener(new ActionListener() {
        	@Override
            public void actionPerformed(final ActionEvent e) {
        		SavedAvatarMenu.this.initFrame.get().setVisible(false);
            	System.out.println("Selcting NEW avatar...");
                menuManager.showInitMenu();
            }
        });

        this.initFrame.get().setResizable(false);
        this.initFrame.get().getContentPane().add(mainPanel);
        this.initFrame.get().setLocationRelativeTo(null);
    }

    @Override
    public void show() {
        if (this.initFrame.isPresent()) {
        	this.getInfoFile();
            this.initFrame.get().setVisible(true);
            System.out.println("Showing SavedAvatar menu...");
            return;
        }
    }

    private void getInfoFile() {
    	listInformation = new ArrayList<>();
    	listInformation = this.controller.getInfoManager().getListJavagotchi();
    	listInformation.forEach(e-> {
    		buttons.get(listInformation.indexOf(e)).setEnabled(true);
			buttons.get(listInformation.indexOf(e)).setText(listInformation.get(listInformation.indexOf(e)).getInfo().getName().toUpperCase());
			System.out.println("\t\tindice" + listInformation.indexOf(e) + "\n\t\tlista: " + listInformation.get(listInformation.indexOf(e)).getInfo().getName().toUpperCase());
    	});
    }
}