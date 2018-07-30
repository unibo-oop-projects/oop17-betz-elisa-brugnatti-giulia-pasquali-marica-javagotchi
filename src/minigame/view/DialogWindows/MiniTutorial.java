package minigame.view.DialogWindows;

import java.util.Arrays;

import javax.swing.JLabel;
import minigame.utility.Utility;

/**
 * 
 * @author maric
 *
 */
public class MiniTutorial extends OptionPane {

	/**
	 * 
	 */
	private static final long serialVersionUID = 54827909957322042L;
	private static final String TUTORIALS = "TUTORIAL";
	private static final String DETAILS_1 = "Toccare i pulsanti colorati per avere punti. Non toccare quelli bianchi!";
	private static final String DETAILS_2 = "Se si tocca i pulsanti con la clessidra, si aumenta di 3 secondi il tempo!";
	private static final String IMAGETUTORIAL = "res/minigame/Tutorial.jpg";


	/**
	 * 
	 */
	public MiniTutorial() {
		super(DETAILS_1 + "\n" + DETAILS_2, TUTORIALS);
	}

	@Override
	public final int optionType() {
		final JLabel imageTutorials = new JLabel(Utility.createIcon(IMAGETUTORIAL,
				(int) this.getPreferredSize().getWidth() * 2, (int) this.getPreferredSize().getHeight() * 6));
		super.setOptions(Arrays.asList(imageTutorials));
		setEvent();
		return 0;

	}

	@Override
	public void setEvent() {
	}

}
