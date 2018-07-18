package javagotchi.view.menu;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;

import javagotchi.controller.Controller;
import javagotchi.controller.InfoManager;
import javagotchi.controller.InfoManagerImpl;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
import javagotchi.model.information.Information;

public class InfoMenu implements Menu {

    private static final double MENU_PERC_WIDTH = 0.32;
    private static final double MENU_PERC_HEIGHT = 0.30;
    private static final int TABLES_NUM = 1;

    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    private InfoManager infoManager;
     private Controller controller;
     
    public InfoMenu(final Controller controller) {
    	this.controller = controller;
    	JPanel mainPanel = new JPanel();
    	JPanel controlPanel = new JPanel();
        this.infoManager = controller.getInfoManager();
        final JButton backButton = new JButton("BACK");
        controlPanel.add(backButton);
        final JButton exitButton = new JButton("EXIT");
        controlPanel.add(exitButton);
        List<Javagotchi> infoList = new ArrayList<>();
        infoList = infoManager.getListJavagotchi();
        System.out.println("Creating InfoMenu..."); 
        this.frame = Optional.of(new JFrame("Tamagotchi - Information"));
        this.frame.get().setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        List<InfoTableLine> lines = new ArrayList<>();
        infoList.forEach(e -> {
        	lines.add(new InfoTableLine(e.getInfo().getName(), e.getInfo().getAvatar().toString(), e.getInfo().getGender().toString(), e.getInfo().getAge()));
        });

        InfoTableModel tableModel = new InfoTableModel(lines, controller);
        JTable valuesTable = new JTable(tableModel);

        JScrollPane scrc1 = new JScrollPane(valuesTable);
        scrc1.setBorder(new TitledBorder("Tamagotchi - Information")); 
        mainPanel.add(scrc1);
        
        backButton.addActionListener(e -> {
        	InfoMenu.this.frame.get().setVisible(false); 
            InfoMenu.this.controller.
            getMenuManager().showMainMenu();
        });

        exitButton.addActionListener(new ActionListener() {
        	@Override
            public void actionPerformed(final ActionEvent e) {
                System.out.println("Exiting application...");
                System.exit(0);
            }
        });

        this.frame.get().getContentPane().add(mainPanel, BorderLayout.CENTER);
        
        this.frame.get().getContentPane().add(controlPanel, BorderLayout.SOUTH);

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
