package minigame.view;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author maric
 *
 */
public abstract class FrameDefault extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8481707000166074215L;
	/**
	 * 
	 */
	protected static final Dimension DIMENSION_DEFAULT_SCREEN = new Dimension(1920, 1080);
	/**
	 * 
	 */
	protected static final Dimension SCREENDIMENSION = Toolkit.getDefaultToolkit().getScreenSize();

	private static final String EXIT_MESSAGE = "Vuoi veramente uscire ?";

	/**
	 * 
	 * @param rateWidth
	 * @param rateHeight
	 */
	public FrameDefault(final double rateWidth, final double rateHeight) {
		super();
		this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		this.setMinimumSize(
				new Dimension((int) (SCREENDIMENSION.width * rateWidth), (int) (SCREENDIMENSION.height * rateHeight)));
		this.setMaximumSize(
				new Dimension((int) (SCREENDIMENSION.width * rateWidth), (int) (SCREENDIMENSION.height * rateHeight)));
		this.setPreferredSize(
				new Dimension((int) (SCREENDIMENSION.width * rateWidth), (int) (SCREENDIMENSION.height * rateHeight)));
		this.setLocationRelativeTo(null); // posiziona al centro il frame
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(final WindowEvent e) {
				if (JOptionPane.showConfirmDialog(FrameDefault.this, EXIT_MESSAGE) == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});
		this.pack();

	}

	/**
	 * 
	 */
	public void display() {
		this.setVisible(true);
	}

	/**
	 * 
	 */
	public void hideWindow() {
		this.setVisible(false);
	}

	/**
	 * 
	 * @return dimension of FrameDefault
	 */
	public static Dimension getDimensionDefaultScreen() {
		return DIMENSION_DEFAULT_SCREEN;
	}

	/**
	 * 
	 */
	protected abstract void setEvent();

}
