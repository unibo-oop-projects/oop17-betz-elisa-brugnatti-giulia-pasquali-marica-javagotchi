package javagotchi.view.menu;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javagotchi.controller.menu.MenuController;
import javagotchi.model.information.Avatar;
/**
 * 
 * @author giulia
 *
 */
public class ViewImpl implements View {

	/*private final Timer foxTimer;
	private final Timer catTimer;
	private final Timer pandaTimer;
	*/
	private MenuManager menu;
	private List<JLabel> imagesAvatarLabelList;
	private List<JLabel> imagesGenderLabelList;
	private List<String> avatarNameList;
	/**
	 * 
	 * @param controller
	 */
	public ViewImpl(final MenuController controller) {
		imagesAvatarLabelList = new ArrayList<JLabel>();
		imagesGenderLabelList = new ArrayList<JLabel>();
		avatarNameList = new ArrayList<>();

		menu = new MenuManagerImpl(controller, this);
		this.setMenu(menu);
		/*
		foxTimer = new Timer(DELAY, controller.getGetOlder());
		catTimer = new Timer(DELAY, controller.getGetOlder());
		pandaTimer = new Timer(DELAY, controller.getGetOlder());*/
		final URL catURL = ViewImpl.class.getResource("/javagotchi/cat.gif");
		final URL pandaURL = ViewImpl.class.getResource("/javagotchi/panda.gif");
		final URL foxURL = ViewImpl.class.getResource("/javagotchi/fox.gif");
		final ImageIcon cat = new ImageIcon(catURL);
		final ImageIcon panda = new ImageIcon(pandaURL);
		final ImageIcon fox = new ImageIcon(foxURL);
		final JLabel imageFox = new JLabel();
		imageFox.setIcon(fox);
		final JLabel imagePanda = new JLabel();
		imagePanda.setIcon(panda);
		final JLabel imageCat = new JLabel();
		imageCat.setIcon(cat);
		imagesAvatarLabelList.add(imageFox);
		imagesAvatarLabelList.add(imagePanda);
		imagesAvatarLabelList.add(imageCat);
		final URL femaleURL = ViewImpl.class.getResource("/javagotchi/female.png");
		final ImageIcon female = new ImageIcon(femaleURL);
		final JLabel imageFemale = new JLabel();
		imageFemale.setIcon(female);
		final URL maleURL = ViewImpl.class.getResource("/javagotchi/male.png");
		final ImageIcon male = new ImageIcon(maleURL);
		final JLabel imageMale = new JLabel();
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