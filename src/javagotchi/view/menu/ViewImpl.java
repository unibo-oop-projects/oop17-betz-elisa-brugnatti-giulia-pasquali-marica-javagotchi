package javagotchi.view.menu;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

import javagotchi.controller.menu.Controller;
import javagotchi.controller.menu.ControllerImpl;
import javagotchi.model.Javagotchi;
import javagotchi.model.JavagotchiImpl;
import javagotchi.model.information.Avatar;

public class ViewImpl<JRadioButtons, Constraint> implements View {
	private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	private static final double WIDTH_PERC = 0.5;
	private static final double HEIGHT_PERC = 0.8;
	private static final int DELAY = 20000;
	private static final int WIDTH = 4;
	private Timer foxTimer;
	private Timer catTimer;
	private Timer pandaTimer;
	private final Controller controller;
	private Javagotchi model;
	private MenuManager menu;
	private List<JLabel> imagesAvatarLabelList = new ArrayList<JLabel>();
	private List<JLabel> imagesGenderLabelList = new ArrayList<JLabel>();
	private List<String> avatarNameList = new ArrayList<>();
	private List<Javagotchi> informationList = new ArrayList<>();
	
	public ViewImpl(final Controller controller) {
		this.controller =  controller;
		this.model = new JavagotchiImpl();
		menu = new MenuManagerImpl(controller, model, this);
		this.setMenu(menu);
		foxTimer = new Timer(DELAY, controller.getGetOlder());
		catTimer = new Timer(DELAY, controller.getGetOlder());
		pandaTimer = new Timer(DELAY, controller.getGetOlder());
		
		final String catURL = "res/javagotchi/cat.gif";
		final ImageIcon cat = new ImageIcon(catURL);
		final String pandaURL = "res/javagotchi/panda.gif";
		final ImageIcon panda = new ImageIcon(pandaURL);
		final String foxURL = "res/javagotchi/fox.gif";
		final ImageIcon fox = new ImageIcon(foxURL);
		
		JLabel imageFox = new JLabel();
		imageFox.setIcon(fox);
		JLabel imagePanda = new JLabel();
		imagePanda.setIcon(panda);
		JLabel imageCat = new JLabel();
		imageCat.setIcon(cat);
		imagesAvatarLabelList.add(imageFox);
		imagesAvatarLabelList.add(imagePanda);
		imagesAvatarLabelList.add(imageCat);
		
		final String femaleURL = "src/javagotchi/view/home/female.gif";
		final ImageIcon female = new ImageIcon(catURL);
		JLabel imageFemale = new JLabel();
		
		final String maleURL = "src/javagotchi/view/home/male.gif";
		final ImageIcon male = new ImageIcon(catURL);
		JLabel imageMale = new JLabel();
		
		imagesGenderLabelList.add(imageMale);
		imagesGenderLabelList.add(imageFemale);
		
		avatarNameList.add(Avatar.FOX.toString());
		avatarNameList.add(Avatar.PANDA.toString());
		avatarNameList.add(Avatar.CAT.toString());
	}

	@Override
	public List<JLabel> getImagesAvatarList() {
		return this.imagesAvatarLabelList;
	}
	
	@Override
	public List<JLabel> getImagesGenderList() {
		return this.imagesAvatarLabelList;
	}

	@Override
	public List<String> getListAvatarName() {
		return avatarNameList;
	}

	@Override
	public MenuManager getMenuManager() {
		return this.menu;
	}

	@Override
	public void setMenu(final MenuManager menu) {
		this.menu = menu;
	}

	public ViewImpl getView() {
		return this;
	}
	
	public void startTimer(final Avatar avatar) {
		if(avatar == Avatar.FOX) {
			foxTimer.restart();
		}else if(avatar == Avatar.PANDA) {
			pandaTimer.restart();
		}else {
			catTimer.restart();
		}
	}
}