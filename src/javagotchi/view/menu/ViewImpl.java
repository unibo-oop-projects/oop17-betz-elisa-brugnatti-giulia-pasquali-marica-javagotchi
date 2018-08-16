package javagotchi.view.menu;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;
import javagotchi.controller.menu.MenuController;
import javagotchi.model.Javagotchi;
import javagotchi.model.information.Avatar;
/**
 * 
 * @author giulia
 *
 * @param <JRadioButtons>
 * @param <Constraint>
 */
public class ViewImpl<JRadioButtons, Constraint> implements View {
	private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	private static final double WIDTH_PERC = 0.5;
	private static final double HEIGHT_PERC = 0.8;
	private static final int DELAY = 20000;
	private static final int WIDTH = 4;
	private Timer foxTimer;
	private Timer catTimer;
	private Timer pandaTimer;
	private final MenuController controller;
	private MenuManager menu;
	private List<JLabel> imagesAvatarLabelList = new ArrayList<JLabel>();
	private List<JLabel> imagesGenderLabelList = new ArrayList<JLabel>();
	private List<String> avatarNameList = new ArrayList<>();
	private List<Javagotchi> informationList = new ArrayList<>();
	/**
	 * 
	 * @param controller
	 */
	public ViewImpl(final MenuController controller) {
		this.controller =  controller;
		menu = new MenuManagerImpl(controller, this);
		this.setMenu(menu);
		foxTimer = new Timer(DELAY, controller.getGetOlder());
		catTimer = new Timer(DELAY, controller.getGetOlder());
		pandaTimer = new Timer(DELAY, controller.getGetOlder());
		final URL catURL = ViewImpl.class.getResource("/javagotchi/cat.gif");
		final URL pandaURL = ViewImpl.class.getResource("/javagotchi/panda.gif");
		final URL foxURL = ViewImpl.class.getResource("/javagotchi/fox.gif");
		final ImageIcon cat = new ImageIcon(catURL);
		final ImageIcon panda = new ImageIcon(pandaURL);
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
		final URL femaleURL = ViewImpl.class.getResource("/javagotchi/female.png");
		final ImageIcon female = new ImageIcon(femaleURL);
		JLabel imageFemale = new JLabel();
		imageFemale.setIcon(female);
		final URL maleURL = ViewImpl.class.getResource("/javagotchi/male.png");
		final ImageIcon male = new ImageIcon(maleURL);
		JLabel imageMale = new JLabel();
		imageMale.setIcon(male);
		imagesGenderLabelList.add(imageMale);
		imagesGenderLabelList.add(imageFemale);
		avatarNameList.add(Avatar.FOX.toString());
		avatarNameList.add(Avatar.PANDA.toString());
		avatarNameList.add(Avatar.CAT.toString());
	}

	@Override
	public final List<JLabel> getImagesAvatarList() {
		return this.imagesAvatarLabelList;
	}
	
	@Override
	public final List<JLabel> getImagesGenderList() {
		return this.imagesGenderLabelList;
	}

	@Override
	public final List<String> getListAvatarName() {
		return avatarNameList;
	}

	@Override
	public final MenuManager getMenuManager() {
		return this.menu;
	}

	@Override
	public final void setMenu(final MenuManager menu) {
		this.menu = menu;
	}
	/**
	 * 
	 * @return
	 */
	@SuppressWarnings("rawtypes") 
	public ViewImpl getView() {
		return this;
	}
	
}